package led.server.feature.lightingMode.pulse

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
import led.server.ui.model.lightingUI.PulseFunctionUI
import led.server.ui.model.lightingUI.asJson
import led.server.ui.model.lightingUI.pulseFunctionUIFromJson
import led.server.ui.util.UiEvent

class PulseViewModel(
    val ledUseCases: LedUseCases,
    val favStore: FavoriteStore
): ViewModel() {

    val function = Functions[2]

    private val _state = MutableStateFlow(PulseState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        _state.update {
            it.copy(
                pulseData = it.pulseData.copy(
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

    fun onEvent (event: PulseEvent) {
        when (event) {
            is PulseEvent.ChangeColor -> {
                _state.update {
                    it.copy(
                        pulseData = it.pulseData.copy(color = event.colorEnvelope.color)
                    )
                }
                if (event.colorEnvelope.fromUser){
                    val c = event.colorEnvelope.hexCode.removePrefix("ff")
                    onUpdateColor(c)
                }
            }
            is PulseEvent.ChangeStepsFloat -> {
                _state.update {
                    it.copy(
                        pulseData = it.pulseData.copy(stepsFloat = event.stepsFloat)
                    )
                }
            }
            is PulseEvent.ChangeAmpRange -> {
                _state.update {
                    it.copy(
                        pulseData = it.pulseData.copy(range = event.range)
                    )
                }
            }
            is PulseEvent.UpdateAmp -> {
                onUpdateAmp()
            }
            is PulseEvent.UpdateSteps -> {
                onUpdateSteps()
            }
            is PulseEvent.SyncFavoriteStore -> {
                onSyncFavoriteStore()
            }
        }
    }

    private fun onUpdateSteps(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("steps", state.value.pulseData.stepsFloat.toInt()))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }
    private fun onUpdateAmp(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("amp0", state.value.pulseData.range.start.toInt()),
                    Param("amp1", state.value.pulseData.range.endInclusive.toInt())
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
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

    private fun onSyncFavoriteStore(){
        viewModelScope.launch {
            favStore.favorite.collect { favorite ->
                if (favorite.effect == function.ID && !favStore.functionLoaded){
                    val newState = pulseFunctionUIFromJson(favorite.params)
                    _state.update {
                        it.copy(
                            pulseData = it.pulseData.copy(
                                color = newState.color,
                                stepsFloat = newState.stepsFloat,
                                range = newState.range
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

    @OptIn(ExperimentalStdlibApi::class)
    fun UpdateAll() {
        val c = state.value.pulseData.color.toArgb().toHexString().removePrefix("ff")
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("steps", state.value.pulseData.stepsFloat.toInt()),
                    Param("amp0", state.value.pulseData.range.start.toInt()),
                    Param("amp1", state.value.pulseData.range.endInclusive.toInt()),
                    Param("color", c)
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    fun updateFavStore(id: Int){
        if (id == function.ID){
            favStore.setEffect(function.ID, _state.value.pulseData.color, _state.value.pulseData.asJson())
        }
    }
}

data class PulseState(
    val pulseData: PulseFunctionUI = PulseFunctionUI()
)

sealed class PulseEvent {
    data class ChangeColor(val colorEnvelope: ColorEnvelope): PulseEvent()
    data class ChangeStepsFloat(val stepsFloat: Float): PulseEvent()
    data class ChangeAmpRange(val range: ClosedFloatingPointRange<Float>): PulseEvent()
    object UpdateSteps: PulseEvent()
    object UpdateAmp: PulseEvent()
    object SyncFavoriteStore: PulseEvent()
}