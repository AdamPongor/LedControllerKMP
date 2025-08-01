package led.server.feature.settings

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import led.server.data.datasource.PreferenceRepository
import led.server.data.util.Param
import led.server.domain.usecases.led.LedUseCases
import led.server.domain.usecases.preferences.PreferenceUseCases
import led.server.ui.model.SettingsUI
import led.server.ui.util.UiEvent

class SettingsViewModel(
    val preferenceUseCases: PreferenceUseCases,
    val ledUseCases: LedUseCases
) : ViewModel() {
    private val _state = MutableStateFlow(SettingsState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        viewModelScope.launch {
            combine(
                preferenceUseCases.getPreferenceUseCase(PreferenceRepository.IP),
                preferenceUseCases.getPreferenceUseCase(PreferenceRepository.NUM_LEDS),
                preferenceUseCases.getPreferenceUseCase(PreferenceRepository.LED_REF_RATE)
            ) { ip: String?, numLeds: Int?, refreshRate: Int? ->
                Triple(ip ?: "", numLeds ?: 0, refreshRate ?: 50)
            }.collect { (ip, leds, refreshRate) ->
                _state.update {
                    it.copy(
                        settingsData = it.settingsData.copy(
                            ip = ip,
                            leds = TextFieldValue(leds.toString(), TextRange(leds.toString().length)),
                            refreshRate = TextFieldValue(refreshRate.toString(), TextRange(refreshRate.toString().length))
                        )
                    )
                }
            }
        }
    }

    fun onEvent (event: SettingsEvent) {
        when (event) {
            is SettingsEvent.ChangeIP -> {
                val newIP = event.ip
                _state.update {
                    it.copy(
                        settingsData = it.settingsData.copy(ip = newIP)
                    )
                }
                viewModelScope.launch {
                    preferenceUseCases.setPreferenceUseCase(PreferenceRepository.IP, newIP)
                }
            }
            is SettingsEvent.ChangeLeds -> {
                try {
                    val newCount = event.leds
                    val intValue = if (newCount.isEmpty()){
                        0
                    } else {
                        newCount.toInt()
                    }
                    if (intValue >= 0){
                        val textFieldVal = TextFieldValue(text = intValue.toString(), TextRange(intValue.toString().length))
                        _state.update {
                            it.copy(
                                settingsData = it.settingsData.copy(leds = textFieldVal)
                            )
                        }
                        viewModelScope.launch {
                            preferenceUseCases.setPreferenceUseCase(PreferenceRepository.NUM_LEDS, intValue)
                        }
                    }
                }
                catch (e: Exception){

                }

            }
            is SettingsEvent.ChangeRefreshRate -> {
                try {
                    val newRate = event.refRate
                    val intValue = if (newRate.isEmpty()) {
                        0
                    } else {
                        newRate.toInt()
                    }
                    if (intValue >= 0) {
                        val textFieldVal = TextFieldValue(
                            text = intValue.toString(),
                            TextRange(intValue.toString().length)
                        )
                        _state.update {
                            it.copy(
                                settingsData = it.settingsData.copy(refreshRate = textFieldVal)
                            )
                        }
                        viewModelScope.launch {
                            preferenceUseCases.setPreferenceUseCase(PreferenceRepository.LED_REF_RATE, intValue)
                        }
                        viewModelScope.launch {
                            ledUseCases.updateServer(Param("refresh", intValue))
                        }
                    }
                }
                catch (e: Exception){

                }
            }
        }
    }
}

data class SettingsState(
    val settingsData: SettingsUI = SettingsUI()
)

sealed class SettingsEvent {
    data class ChangeIP(val ip: String): SettingsEvent()
    data class ChangeLeds(val leds: String): SettingsEvent()
    data class ChangeRefreshRate(val refRate: String): SettingsEvent()
}