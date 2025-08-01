package led.server.ui.common.control

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.skydoves.colorpicker.compose.AlphaTile
import com.github.skydoves.colorpicker.compose.BrightnessSlider
import com.github.skydoves.colorpicker.compose.ColorEnvelope
import com.github.skydoves.colorpicker.compose.ColorPickerController
import com.github.skydoves.colorpicker.compose.HsvColorPicker

@OptIn(ExperimentalStdlibApi::class)
@Composable
fun ColorPicker(
    initialColor: Color = Color.White,
    onColorChanged: (ColorEnvelope) -> Unit,
    controller: ColorPickerController
){
    controller.wheelColor = Color.Black
    controller.wheelAlpha = 0.5f
    controller.debounceDuration = 100

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HsvColorPicker(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .aspectRatio(1f)
                .padding(10.dp),
            controller = controller,
            onColorChanged = onColorChanged,
            initialColor = initialColor
        )
        BrightnessSlider(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(10.dp)
                .padding(bottom = 0.dp)
                .height(30.dp),
            controller = controller,
            //wheelImageBitmap = ImageBitmap.imageResource(R.drawable.baseline_fingerprint_24)
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            AlphaTile(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .border(1.dp, SolidColor(MaterialTheme.colorScheme.onSecondaryContainer), RoundedCornerShape(6.dp))
                ,
                controller = controller
            )

            Text(
                text = "#${controller.selectedColor.value.toArgb().toHexString(HexFormat.UpperCase).removePrefix("FF")}",
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                fontSize = 20.sp
            )
        }
    }
}