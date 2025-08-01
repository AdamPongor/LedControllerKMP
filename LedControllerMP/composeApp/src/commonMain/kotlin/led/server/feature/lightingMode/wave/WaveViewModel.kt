package led.server.feature.lightingMode.wave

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
import led.server.data.datasource.PreferenceRepository
import led.server.data.util.FavoriteStore
import led.server.data.util.Functions
import led.server.data.util.Param
import led.server.domain.usecases.led.LedUseCases
import led.server.domain.usecases.preferences.PreferenceUseCases
import led.server.ui.model.lightingUI.WaveFunctionUI
import led.server.ui.model.lightingUI.asJson
import led.server.ui.model.lightingUI.waveFunctionUIFromJson
import led.server.ui.util.UiEvent

class WaveViewModel(
    val ledUseCases: LedUseCases,
    val favStore: FavoriteStore,
    val preferenceUseCases: PreferenceUseCases
): ViewModel() {

    val function = Functions[0]

    private val _state = MutableStateFlow(WaveState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        _state.update {
            it.copy(
                waveData = it.waveData.copy(
                    colorPickerController = ColorPickerController(viewModelScope)
                )
            )
        }
        viewModelScope.launch {
            preferenceUseCases
                .getPreferenceUseCase(key = PreferenceRepository.NUM_LEDS)
                .collect { maxNullable ->
                    val max = maxNullable ?: 0 // fallback to 0 if null
                    _state.update {
                        it.copy(
                            maxNum = max
                        )
                    }
                }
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

    fun onEvent (event: WaveEvent) {
        when (event) {
            is WaveEvent.ChangeColor -> {
                _state.update {
                    it.copy(
                        waveData = it.waveData.copy(color = event.colorEnvelope.color)
                    )
                }
                if (event.colorEnvelope.fromUser){
                    val c = event.colorEnvelope.hexCode.removePrefix("ff")
                    onUpdateColor(c)
                }
            }
            is WaveEvent.ChangeAmpRange -> {
                _state.update {
                    it.copy(
                        waveData = it.waveData.copy(range = event.range)
                    )
                }
            }
            is WaveEvent.ChangeStepsFloat -> {
                _state.update {
                    it.copy(
                        waveData = it.waveData.copy(stepsFloat = event.stepsFloat)
                    )
                }
            }
            is WaveEvent.ChangeWavelength -> {
                _state.update {
                    it.copy(
                        waveData = it.waveData.copy(wave = event.wave)
                    )
                }
            }
            WaveEvent.UpdateAmp -> {
                onUpdateAmp()
            }
            WaveEvent.UpdateSteps -> {
                onUpdateSteps()
            }
            WaveEvent.UpdateWave -> {
                onUpdateWavelength()
            }
            WaveEvent.SyncFavoriteStore -> {
                onSyncFavoriteStore()
            }
        }
    }
    private fun onUpdateSteps(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("steps", state.value.waveData.stepsFloat.toInt()))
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
                    Param("amp0", state.value.waveData.range.start.toInt()),
                    Param("amp1", state.value.waveData.range.endInclusive.toInt())
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }
    private fun onUpdateWavelength(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("wave", state.value.waveData.wave.toInt()))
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
                    val newState = waveFunctionUIFromJson(favorite.params)
                    _state.update {
                        it.copy(
                            waveData = it.waveData.copy(
                                color = newState.color,
                                wave = newState.wave,
                                stepsFloat = newState.stepsFloat,
                                range = newState.range,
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
        if (id == function.ID){
            favStore.setEffect(function.ID, _state.value.waveData.color, _state.value.waveData.asJson())
        }
    }

    @OptIn(ExperimentalStdlibApi::class)
    fun UpdateAll(){
        val c = state.value.waveData.color.toArgb().toHexString().removePrefix("ff")
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("steps", state.value.waveData.stepsFloat.toInt()),
                    Param("amp0", state.value.waveData.range.start.toInt()),
                    Param("amp1", state.value.waveData.range.endInclusive.toInt()),
                    Param("wave", state.value.waveData.wave.toInt()),
                    Param("color", c)
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }
}


data class WaveState(
    val waveData: WaveFunctionUI = WaveFunctionUI(),
    val maxNum: Int = 0
)

sealed class WaveEvent {
    data class ChangeColor(val colorEnvelope: ColorEnvelope): WaveEvent()
    data class ChangeStepsFloat(val stepsFloat: Float): WaveEvent()
    data class ChangeAmpRange(val range: ClosedFloatingPointRange<Float>): WaveEvent()
    data class ChangeWavelength(val wave: Float): WaveEvent()
    object UpdateSteps: WaveEvent()
    object UpdateAmp: WaveEvent()
    object UpdateWave: WaveEvent()
    object SyncFavoriteStore: WaveEvent()
}