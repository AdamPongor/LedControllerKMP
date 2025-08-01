package led.server.ui.model

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue

data class SettingsUI (
    val ip: String = "",
    val leds: TextFieldValue = TextFieldValue(text = 0.toString(), TextRange(0.toString().length)),
    val refreshRate: TextFieldValue = TextFieldValue(text = 50.toString(), TextRange(50.toString().length))
)