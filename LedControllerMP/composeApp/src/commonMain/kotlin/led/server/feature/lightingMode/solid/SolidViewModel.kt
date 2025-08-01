package led.server.feature.lightingMode.solid

import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.skydoves.colorpicker.compose.ColorEnvelope
import com.github.skydoves.colorpicker.compose.ColorPickerController
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import led.server.data.util.FavoriteStore
import led.server.data.util.Functions
import led.server.data.util.Param
import led.server.domain.usecases.led.LedUseCases
import led.server.ui.model.lightingUI.SolidFunctionUI
import led.server.ui.model.lightingUI.asJson
import led.server.ui.model.lightingUI.solidFunctionUIFromJson
import led.server.ui.util.UiEvent

class SolidViewModel(
    val ledUseCases: LedUseCases,
    val favStore: FavoriteStore
): ViewModel() {

    val function = Functions[1]

    private val _state = MutableStateFlow(SolidState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        _state.update {
            it.copy(
                solidData = it.solidData.copy(
                    colorPickerController = ColorPickerController(viewModelScope)
                )
            )
        }
        viewModelScope.launch {
            favStore.onFavoriteLoaded.collect {
                onSyncFavoriteStore()
                UpdateAll()
            }
        }
        viewModelScope.launch {
            favStore.favoriteSyncEvent.collect { event ->
                updateFavStore(event.lightingId)
            }
        }
    }

    fun onEvent (event: SolidEvent) {
        when (event) {
            is SolidEvent.ChangeColor -> {
                _state.update {
                    it.copy(
                        solidData = it.solidData.copy(color = event.colorEnvelope.color)
                    )
                }
                if (event.colorEnvelope.fromUser) {
                    val c = event.colorEnvelope.hexCode.removePrefix("ff")
                    onUpdateColor(c)
                }
            }
            is SolidEvent.SyncFavoriteStore -> {
                onSyncFavoriteStore()
            }
        }
    }

    private fun onSyncFavoriteStore(){
        viewModelScope.launch {
            favStore.favorite.collect { favorite ->
                if (favorite.effect == function.ID && !favStore.functionLoaded){
                    val newState = solidFunctionUIFromJson(favorite.params)
                    _state.update {
                        it.copy(
                            solidData = it.solidData.copy(
                                color = newState.color,
                            ).also {
                                it.colorPickerController?.selectByColor(newState.color, false)
                            }
                        )
                    }
                    favStore.functionLoaded = true
                }
            }
        }
    }

    fun updateFavStore(id: Int){
        if(id == function.ID){
            favStore.setEffect(function.ID, _state.value.solidData.color, _state.value.solidData.asJson())
        }
    }

    private fun onUpdateColor(c: String){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("color", c))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    @OptIn(ExperimentalStdlibApi::class)
    fun UpdateAll() {
        val c = state.value.solidData.color.toArgb().toHexString().removePrefix("ff")
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("color", c)
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }
}

data class SolidState(
    val solidData: SolidFunctionUI = SolidFunctionUI()
)

sealed class SolidEvent {
    data class ChangeColor(val colorEnvelope: ColorEnvelope): SolidEvent()
    object SyncFavoriteStore: SolidEvent()
}