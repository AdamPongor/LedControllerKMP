package led.server.feature.extraLightingMode.sparkle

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
import led.server.data.util.ExtraFunctions
import led.server.data.util.FavoriteStore
import led.server.data.util.Param
import led.server.domain.usecases.led.LedUseCases
import led.server.ui.model.lightingUI.SparkleFunctionUI
import led.server.ui.model.lightingUI.asJson
import led.server.ui.model.lightingUI.sparkleFunctionUIFromJson
import led.server.ui.util.UiEvent

class SparkleViewModel(
    val ledUseCases: LedUseCases,
    val favStore: FavoriteStore
): ViewModel() {

    val extra = ExtraFunctions[2]

    private val _state = MutableStateFlow(SparkleState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        _state.update {
            it.copy(
                sparkleData = it.sparkleData.copy(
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
                updateFavStore(event.extraId)
            }
        }
    }

    fun onEvent (event: SparkleEvent) {
        when (event) {
            is SparkleEvent.ChangeColor -> {
                _state.update {
                    it.copy(
                        sparkleData = it.sparkleData.copy(color = event.colorEnvelope.color)
                    )
                }
                if (event.colorEnvelope.fromUser){
                    val c = event.colorEnvelope.hexCode.removePrefix("ff")
                    onUpdateColor(c)
                }
            }

            is SparkleEvent.ChangeChance -> {
                _state.update {
                    it.copy(
                        sparkleData = it.sparkleData.copy(chance = event.chance)
                    )
                }
            }
            is SparkleEvent.ChangeMaxRands -> {
                _state.update {
                    it.copy(
                        sparkleData = it.sparkleData.copy(maxRands = event.maxRands)
                    )
                }
            }
            is SparkleEvent.ChangeRandRange -> {
                _state.update {
                    it.copy(
                        sparkleData = it.sparkleData.copy(randSteps = event.randRange)
                    )
                }
            }
            is SparkleEvent.UpdateChance -> {
                onUpdateChance()
            }
            is SparkleEvent.UpdateMaxRands -> {
                onUpdateMaxRands()
            }
            is SparkleEvent.UpdateRandRange -> {
                onUpdateRandSteps()
            }
            is SparkleEvent.SyncFavoriteStore -> {
                onSyncFavoriteStore()
            }
        }
    }

    private fun onUpdateColor(c: String){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("extraColor", c))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateMaxRands(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("maxRands", state.value.sparkleData.maxRands.toInt()))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateChance(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(Param("chance", state.value.sparkleData.chance.toInt()))
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onUpdateRandSteps(){
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("randStepsMin", state.value.sparkleData.randSteps.start.toInt()),
                    Param("randStepsMax", state.value.sparkleData.randSteps.endInclusive.toInt())
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    private fun onSyncFavoriteStore(){
        viewModelScope.launch {
            favStore.favorite.collect { favorite ->
                if (favorite.extra == extra.ID && !favStore.extraLoaded){
                    val newState = sparkleFunctionUIFromJson(favorite.extraParams)
                    _state.update {
                        it.copy(
                            sparkleData = it.sparkleData.copy(
                                color = newState.color,
                                randSteps = newState.randSteps,
                                maxRands = newState.maxRands,
                                chance = newState.chance
                            ).also {
                                it.colorPickerController?.selectByColor(newState.color, false)
                            }
                        )
                    }
                    favStore.extraLoaded = true
                }
            }
        }
    }

    @OptIn(ExperimentalStdlibApi::class)
    fun UpdateAll() {
        val c = state.value.sparkleData.color.toArgb().toHexString().removePrefix("ff")
        viewModelScope.launch {
            try {
                ledUseCases.updateServer(
                    Param("extraColor", c),
                    Param("maxRands", state.value.sparkleData.maxRands.toInt()),
                    Param("chance", state.value.sparkleData.chance.toInt()),
                    Param("randStepsMin", state.value.sparkleData.randSteps.start.toInt()),
                    Param("randStepsMax", state.value.sparkleData.randSteps.endInclusive.toInt())
                )
                _uiEvent.send(UiEvent.Success)
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Failure(e.toString()))
            }
        }
    }

    fun updateFavStore(id: Int){
        if (id == extra.ID) {
            favStore.setExtra(extra.ID, _state.value.sparkleData.color, _state.value.sparkleData.asJson())
        }
    }
}

data class SparkleState(
    val sparkleData: SparkleFunctionUI = SparkleFunctionUI()
)

sealed class SparkleEvent {
    data class ChangeColor(val colorEnvelope: ColorEnvelope) : SparkleEvent()
    data class ChangeChance(val chance: Float) : SparkleEvent()
    data class ChangeMaxRands(val maxRands: Float) : SparkleEvent()
    data class ChangeRandRange(val randRange: ClosedFloatingPointRange<Float>) : SparkleEvent()
    object UpdateMaxRands : SparkleEvent()
    object UpdateChance : SparkleEvent()
    object UpdateRandRange : SparkleEvent()
    object SyncFavoriteStore: SparkleEvent()
}