package led.server.feature.lightingMode.fade

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import led.server.data.util.FavoriteStore
import led.server.data.util.Functions
import led.server.data.util.Param
import led.server.data.util.parseGradient
import led.server.domain.usecases.led.LedUseCases
import led.server.ui.model.lightingUI.FadeFunctionUI
import led.server.ui.model.lightingUI.asJson
import led.server.ui.model.lightingUI.fadeFunctionUIFromJson
import led.server.ui.util.UiEvent
import kotlin.random.Random

class FadeViewModel(
    val ledUseCases: LedUseCases,
    val favStore: FavoriteStore
): ViewModel() {

    val function = Functions[3]

    private val _state = MutableStateFlow(FadeState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    val rainbow =
        mutableListOf(Color.Red, Color.Yellow, Color.Green, Color.Cyan, Color.Blue, Color.Magenta)

    init {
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


    fun onEvent (event: FadeEvent) {
        when (event) {
            is FadeEvent.ChangeColorPickerDialog -> {
                _state.update {
                    it.copy(
                        fadeData = it.fadeData.copy(showColorPicker = event.showColorPicker)
                    )
                }
            }
            is FadeEvent.ChangeColors -> {
                _state.update {
                    it.copy(
                        fadeData = it.fadeData.copy(colors = event.colors)
                    )
                }
            }
            is FadeEvent.ChangeOptionIndex -> {
                _state.update {
                    it.copy(
                        fadeData = it.fadeData.copy(fadeOptionIndex = event.fadeOptionIndex)
                    )
                }
            }
            is FadeEvent.ChangeColorIndex -> {
                _state.update {
                    it.copy(
                        fadeData = it.fadeData.copy(selectedColorIndex = event.selectedColorIndex)
                    )
                }
            }
            is FadeEvent.ChangeStepsFloat -> {
                _state.update {
                    it.copy(
                        fadeData = it.fadeData.copy(stepsFloat = event.stepsFloat)
                    )
                }
            }
            is FadeEvent.UpdateRainbowParams -> {
                onUpdateRainbow()
            }
            is FadeEvent.UpdateCustomParams -> {
                onUpdateCustom()
            }
            is FadeEvent.UpdateSteps -> {
                onUpdateSteps()
            }
            is FadeEvent.SyncFavoriteStore -> {
                onSyncFavoriteStore()
            }
            is FadeEvent.UpdateRandomParams -> {
                onUpdateRandom()
            }
        }
    }

    private fun getRandColors(): List<Color>{
        val rands = mutableListOf<Color>()
        val num = (2..10).shuffled().first()

        (0..<num).forEach {
            rands.add(Color(
                red = Random.nextFloat(),
                green = Random.nextFloat(),
                blue = Random.nextFloat()
            ))
        }
        return rands
    }

    private fun onUpdateRandom(){

        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("gradient", parseGradient(getRandColors())))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateRainbow(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("gradient", parseGradient(rainbow)))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateCustom(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("gradient", parseGradient(state.value.fadeData.colors)))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateSteps(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("steps", state.value.fadeData.stepsFloat.toInt()))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onSyncFavoriteStore(){
        viewModelScope.launch {
            favStore.favorite.collect { favorite ->
                if (favorite.effect == function.ID && !favStore.functionLoaded){
                    val newState = fadeFunctionUIFromJson(favorite.params)
                    _state.update {
                        it.copy(
                            fadeData = it.fadeData.copy(
                                colors = newState.colors,
                                fadeOptionIndex = newState.fadeOptionIndex,
                                stepsFloat = newState.stepsFloat,
                                showColorPicker = false
                            )
                        )
                    }
                    favStore.functionLoaded = true
                }
            }
        }
    }

    fun updateFavStore(id: Int){
        if (id == function.ID){
            favStore.setEffect(function.ID, _state.value.fadeData.colors[0], _state.value.fadeData.asJson())
        }
    }

    fun UpdateAll() {
        var option = when (state.value.fadeData.fadeOptionIndex){
            0 -> parseGradient(getRandColors())
            1 -> parseGradient(rainbow)
            else -> parseGradient(state.value.fadeData.colors)
        }
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("gradient", option),
                    Param("steps", state.value.fadeData.stepsFloat.toInt())
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }
}

data class FadeState(
    val fadeData: FadeFunctionUI = FadeFunctionUI()
)

sealed class FadeEvent {
    data class ChangeColorPickerDialog(val showColorPicker: Boolean) : FadeEvent()
    data class ChangeColors(val colors: List<Color>) : FadeEvent()
    data class ChangeOptionIndex(val fadeOptionIndex: Int) : FadeEvent()
    data class ChangeColorIndex(val selectedColorIndex: Int) : FadeEvent()
    data class ChangeStepsFloat(val stepsFloat: Float) : FadeEvent()
    object UpdateCustomParams : FadeEvent()
    object UpdateRainbowParams : FadeEvent()
    object UpdateSteps : FadeEvent()
    object SyncFavoriteStore : FadeEvent()
    object UpdateRandomParams : FadeEvent()
}
