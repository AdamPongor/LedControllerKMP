package led.server.feature.control

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import led.server.data.datasource.PreferenceRepository
import led.server.data.entity.FavoriteEntity
import led.server.data.util.FavoriteStore
import led.server.data.util.Param
import led.server.domain.usecases.favorite.FavoriteUseCases
import led.server.domain.usecases.led.LedUseCases
import led.server.domain.usecases.preferences.PreferenceUseCases
import led.server.ui.model.ControlUI
import led.server.ui.model.ScreenOption
import led.server.ui.util.UiEvent

class ControlViewModel (
    private val LedOperations: LedUseCases,
    private val favoriteOperations: FavoriteUseCases,
    private val favStore: FavoriteStore,
    val preferenceUseCases: PreferenceUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(ControlState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        viewModelScope.launch {
            favStore.favorite.collect { fav ->
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(
                            favorite = fav
                        )
                    )
                }
            }
        }
        viewModelScope.launch {
            favoriteOperations.getFavorites().collect { allFavorites ->
                _state.update {
                    it.copy(controlData = it.controlData.copy(
                        favNames = allFavorites.map { it.name }
                    ))
                }
            }
        }
        viewModelScope.launch {
            preferenceUseCases.getPreferenceUseCase(PreferenceRepository.LED_REF_RATE).collect { refRate ->
                try {
                    LedOperations.updateServer(
                        Param("program", state.value.controlData.LightMode),
                        Param("extraProgram", state.value.controlData.ExtraLightMode),
                        Param("refresh", refRate ?: 50)
                    )
                    _uiEvent.send(UiEvent.Success)
                } catch (e: Exception) {
                    _uiEvent.send(UiEvent.Failure(e.toString()))
                }
            }
        }
    }

    fun onEvent (event: ControlEvent) {
        when (event) {
            is ControlEvent.ChangeDialog -> {
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(showDialog = event.showDialog)
                    )
                }
            }
            is ControlEvent.ChangeExtraDialog -> {
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(showExtraDialog = event.showExtraDialog)
                    )
                }
            }
            is ControlEvent.ChangeSaveDialog -> {
                viewModelScope.launch {
                    favStore.triggerFavoriteSync(state.value.controlData.LightMode, state.value.controlData.ExtraLightMode)
                    _state.update {
                        it.copy(
                            controlData = it.controlData.copy(showSaveDialog = event.showSaveDialog)
                        )
                    }
                }
            }
            is ControlEvent.ChangeLightMode -> {
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(
                            LightMode = event.lightMode,
                            CurrentScreen = ScreenOption.LIGHTING
                        )
                    )
                }
                onUpdateLightingMode()
            }
            is ControlEvent.ChangeExtraEffect -> {
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(
                            ExtraLightMode = event.extraLightMode,
                            CurrentScreen = ScreenOption.EXTRA
                        )
                    )
                }
                onUpdateExtraMode()
            }
            is ControlEvent.ShowFavorites -> {
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(CurrentScreen = ScreenOption.FAVORITES)
                    )
                }
            }
            is ControlEvent.SaveFavorite -> {
                viewModelScope.launch {
                    val favorites = favoriteOperations.getFavorites().first()
                    val currentName = _state.value.controlData.favorite.name
                    val existingFavorite = favorites.firstOrNull { it.name == currentName }
                    if (existingFavorite != null) {
                        favStore.setId(existingFavorite.id) // set id if found
                    } else {
                        favStore.setId(null)
                    }

                    favoriteOperations.saveFavorite()
                }
            }
            is ControlEvent.SwitchPower -> {
                _state.update {
                    it.copy(
                        controlData = it.controlData.copy(
                            isOn = !state.value.controlData.isOn
                        )
                    )
                }
                viewModelScope.launch {
                    try {
                        LedOperations.updateServer(
                            Param("on", if (state.value.controlData.isOn) 1 else 0)
                        )
                        _uiEvent.send(UiEvent.Success)
                    } catch (e: Exception) {
                        _uiEvent.send(UiEvent.Failure(e.toString()))
                    }
                }
            }
        }
    }

    private fun onUpdateLightingMode(){
        viewModelScope.launch {
            try {
                LedOperations.updateServer(Param("program", state.value.controlData.LightMode))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateExtraMode(){
        viewModelScope.launch {
            try {
                LedOperations.updateServer(Param("extraProgram", state.value.controlData.ExtraLightMode))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }
    fun setFavName(name: String){
        viewModelScope.launch {
            favStore.setName(name)
        }
    }
    fun loadFavorite(favoriteEntity: FavoriteEntity){
        favStore.functionLoaded = false
        favStore.extraLoaded = false
        favStore.loadFavorite(favoriteEntity)
        _state.update {
            it.copy(
                controlData = it.controlData.copy(
                    LightMode = favoriteEntity.effect,
                    ExtraLightMode = favoriteEntity.extra,
                    CurrentScreen = ScreenOption.LIGHTING
                )
            )
        }
        viewModelScope.launch {
            try {
                LedOperations.updateServer(
                    Param("program", state.value.controlData.LightMode),
                    Param("extraProgram", state.value.controlData.ExtraLightMode)
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
        viewModelScope.launch {
            favStore.notifyFavoriteLoaded()
        }
    }
}

data class ControlState(
    val controlData: ControlUI = ControlUI()
)

sealed class ControlEvent {
    data class ChangeDialog(val showDialog: Boolean): ControlEvent()
    data class ChangeExtraDialog(val showExtraDialog: Boolean): ControlEvent()
    data class ChangeSaveDialog(val showSaveDialog: Boolean): ControlEvent()
    data class ChangeLightMode(val lightMode: Int): ControlEvent()
    data class ChangeExtraEffect(val extraLightMode: Int): ControlEvent()
    object ShowFavorites: ControlEvent()
    object SaveFavorite: ControlEvent()
    object SwitchPower: ControlEvent()
}