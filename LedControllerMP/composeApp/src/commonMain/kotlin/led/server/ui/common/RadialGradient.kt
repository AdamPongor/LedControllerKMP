package led.server.ui.common

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush

@Composable
fun largeRadialGradient(): Brush {
    val color1 = MaterialTheme.colorScheme.onPrimaryContainer
    val color2 = MaterialTheme.colorScheme.primary

    return object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            val center = Offset(size.width * 0.8f, size.height * 0.4f)
            return RadialGradientShader(
                colors = listOf(color1, color2),
                center = center,
                radius = biggerDimension / 2f,
                colorStops = listOf(0f, 0.95f)
            )
        }
    }
}

@Composable
fun Modifier.dualRadialGradientBackground(
    color1: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    color2: Color = MaterialTheme.colorScheme.primary,
    color3: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    color4: Color = MaterialTheme.colorScheme.primary
): Modifier = this.then(
    Modifier.drawWithCache {
        val biggerDimension = maxOf(size.width, size.height)

        val gradient1 = RadialGradientShader(
            colors = listOf(color1, color2),
            center = Offset(size.width * 0.3f, size.height * 0.8f),
            radius = biggerDimension / 3f,
            colorStops = listOf(0f, 1f)
        )

        val gradient2 = RadialGradientShader(
            colors = listOf(color3, color4),
            center = Offset(size.width * 0.7f, size.height * 0.3f),
            radius = biggerDimension / 3f,
            colorStops = listOf(0f, 1f)
        )

        val paint1 = Paint().apply {
            shader = gradient1
            this.alpha = 1f
        }
        val paint2 = Paint().apply {
            shader = gradient2
            this.alpha = 0.5f
        }

        onDrawBehind {
            drawContext.canvas.drawRect(Rect(Offset.Zero, size), paint1)
            drawContext.canvas.drawRect(Rect(Offset.Zero, size), paint2)
        }
    }
)