package led.server.ui.model.lightingUI

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.github.skydoves.colorpicker.compose.ColorPickerController
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

data class PulseFunctionUI (
    val color: Color = Color.Red,
    val colorPickerController: ColorPickerController? = null,
    val stepsFloat: Float = 20f,
    val range: ClosedFloatingPointRange<Float> = 0f..255f,
)

@Serializable
data class PulseFunctionSerializable(
    val color: Int,
    val stepsFloat: Float,
    val rangeStart: Float,
    val rangeEnd: Float
)

fun PulseFunctionUI.toSerializable(): PulseFunctionSerializable {
    return PulseFunctionSerializable(
        color = color.toArgb(),
        stepsFloat = stepsFloat,
        rangeStart = range.start,
        rangeEnd = range.endInclusive
    )
}

fun PulseFunctionUI.asJson(): String {
    return Json.encodeToString(this.toSerializable())
}

fun PulseFunctionSerializable.toUI(): PulseFunctionUI {
    return PulseFunctionUI(
        color = Color(color),
        stepsFloat = stepsFloat,
        range = rangeStart..rangeEnd
    )
}

fun pulseFunctionUIFromJson(json: String): PulseFunctionUI {
    val serializable = Json.decodeFromString<PulseFunctionSerializable>(json)
    return serializable.toUI()
}