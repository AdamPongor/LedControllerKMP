package led.server.data.util

import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.baseline_block_24
import ledserver.composeapp.generated.resources.outline_auto_awesome_24
import ledserver.composeapp.generated.resources.outline_function_24
import ledserver.composeapp.generated.resources.outline_lightbulb_24
import ledserver.composeapp.generated.resources.outline_looks_24
import ledserver.composeapp.generated.resources.outline_settings_remote_24
import ledserver.composeapp.generated.resources.outline_vital_signs_24
import ledserver.composeapp.generated.resources.round_gradient_24
import ledserver.composeapp.generated.resources.rounded_electric_bolt_24
import ledserver.composeapp.generated.resources.sharp_tsunami_24
import org.jetbrains.compose.resources.DrawableResource

data class LightingType(
    val ID: Int,
    val name: String,
    val iconID: DrawableResource
)

val Functions = listOf(
    LightingType(0, "Sine Wave" , Res.drawable.outline_function_24),
    LightingType(1, "Solid Color", Res.drawable.outline_lightbulb_24),
    LightingType(2, "Pulse", Res.drawable.outline_vital_signs_24),
    LightingType(3, "Fade", Res.drawable.round_gradient_24),
    LightingType(4, "Remote Control", Res.drawable.outline_settings_remote_24),
    LightingType(5, "Rainbow", Res.drawable.outline_looks_24)
)

val ExtraFunctions = listOf(
    LightingType(0, "None", Res.drawable.baseline_block_24),
    LightingType(1, "Lightning", Res.drawable.rounded_electric_bolt_24),
    LightingType(2, "Sparkle", Res.drawable.outline_auto_awesome_24),
    LightingType(3, "Wave", Res.drawable.sharp_tsunami_24)
)

fun List<LightingType>.getIconById(id: Int): DrawableResource {
    return this.find { it.ID == id }?.iconID
        ?: error("LightingType with ID $id not found")
}