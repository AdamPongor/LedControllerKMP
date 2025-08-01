package led.server.ui.model.lightingUI

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

data class FadeFunctionUI(
    val showColorPicker: Boolean = false,
    val colors: List<Color> = listOf(Color.Red, Color.Black),
    val fadeOptionIndex: Int = 0,
    val selectedColorIndex: Int = 0,
    val stepsFloat: Float = 20f
)

@Serializable
data class FadeFunctionSerializable(
    val colors: List<Int>,
    val fadeOptionIndex: Int,
    val stepsFloat: Float
)

fun FadeFunctionUI.toSerializable(): FadeFunctionSerializable {
    return FadeFunctionSerializable(
        colors = colors.map { it.toArgb() },
        fadeOptionIndex = fadeOptionIndex,
        stepsFloat = stepsFloat
    )
}

fun FadeFunctionUI.asJson(): String {
    return Json.encodeToString(this.toSerializable())
}

fun FadeFunctionSerializable.toUI(): FadeFunctionUI {
    return FadeFunctionUI(
        colors = colors.map { Color(it) },
        fadeOptionIndex = fadeOptionIndex,
        stepsFloat = stepsFloat
    )
}

fun fadeFunctionUIFromJson(json: String): FadeFunctionUI {
    val serializable = Json.decodeFromString<FadeFunctionSerializable>(json)
    return serializable.toUI()
}