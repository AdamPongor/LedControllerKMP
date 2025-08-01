package led.server.ui.model.lightingUI

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.github.skydoves.colorpicker.compose.ColorPickerController
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

data class SolidFunctionUI (
    val color: Color = Color.Red,
    val colorPickerController: ColorPickerController? = null,
)

@Serializable
data class SolidFunctionSerializable(
    val color: Int
)

fun SolidFunctionUI.toSerializable(): SolidFunctionSerializable {
    return SolidFunctionSerializable(
        color = color.toArgb()
    )
}

fun SolidFunctionUI.asJson(): String {
    return Json.encodeToString(this.toSerializable())
}

fun SolidFunctionSerializable.toUI(): SolidFunctionUI {
    return SolidFunctionUI(
        color = Color(color)
    )
}

fun solidFunctionUIFromJson(json: String): SolidFunctionUI {
    val serializable = Json.decodeFromString<SolidFunctionSerializable>(json)
    return serializable.toUI()
}