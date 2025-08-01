package led.server.ui.model.lightingUI

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.github.skydoves.colorpicker.compose.ColorPickerController
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

data class WaveFunctionUI (
    val color: Color = Color.Red,
    val colorPickerController: ColorPickerController? = null,
    val stepsFloat: Float = 20f,
    val range: ClosedFloatingPointRange<Float> = 0f..255f,
    val wave: Float = 5f
)

@Serializable
data class WaveFunctionSerializable(
    val color: Int,
    val stepsFloat: Float,
    val rangeStart: Float,
    val rangeEnd: Float,
    val wave: Float
)

fun WaveFunctionUI.toSerializable(): WaveFunctionSerializable {
    return WaveFunctionSerializable(
        color = color.toArgb(),
        stepsFloat = stepsFloat,
        rangeStart = range.start,
        rangeEnd = range.endInclusive,
        wave = wave
    )
}

fun WaveFunctionUI.asJson(): String {
    return Json.encodeToString(this.toSerializable())
}

fun WaveFunctionSerializable.toUI(): WaveFunctionUI {
    return WaveFunctionUI(
        color = Color(color),
        stepsFloat = stepsFloat,
        range = rangeStart..rangeEnd,
        wave = wave
    )
}

fun waveFunctionUIFromJson(json: String): WaveFunctionUI {
    val serializable = Json.decodeFromString<WaveFunctionSerializable>(json)
    return serializable.toUI()
}