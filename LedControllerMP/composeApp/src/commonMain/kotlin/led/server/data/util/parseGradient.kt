package led.server.data.util

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

@OptIn(ExperimentalStdlibApi::class)
fun parseGradient(colors: List<Color>): String{
    val builder = StringBuilder()

    builder.append("${colors.size}_")

    colors.forEach { c ->
        builder.append("${c.toArgb().toHexString().substring(2, 8).uppercase()}_")
    }

    //Log.d("xdd", builder.trimEnd(',').toString() )
    return builder.trimEnd(',').toString()
}