package led.server.ui.model.lightingUI

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.github.skydoves.colorpicker.compose.ColorPickerController
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

data class SparkleFunctionUI (
    val color: Color = Color.White,
    val colorPickerController: ColorPickerController? = null,
    val chance: Float = 20f,
    val maxRands: Float = 20f,
    val randSteps: ClosedFloatingPointRange<Float> = 20f..50f,
)

@Serializable
data class SparkleFunctionSerializable(
    val color: Int,
    val chance: Float,
    val maxRands: Float,
    val randStepsStart: Float,
    val randStepsEnd: Float
)

fun SparkleFunctionUI.toSerializeble(): SparkleFunctionSerializable {
    return SparkleFunctionSerializable(
        color = color.toArgb(),
        chance = chance,
        maxRands = maxRands,
        randStepsStart = randSteps.start,
        randStepsEnd = randSteps.endInclusive
    )
}

fun SparkleFunctionUI.asJson(): String {
    return Json.encodeToString(this.toSerializeble())
}

fun SparkleFunctionSerializable.toUI(): SparkleFunctionUI {
    return SparkleFunctionUI(
        color = Color(color),
        chance = chance,
        maxRands = maxRands,
        randSteps = randStepsStart..randStepsEnd
    )
}

fun sparkleFunctionUIFromJson(json: String): SparkleFunctionUI {
    val serializable = Json.decodeFromString<SparkleFunctionSerializable>(json)
    return serializable.toUI()
}