package led.server.ui.common.control

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun ParamSlider(
    value: Float,
    min: Float,
    max: Float,
    icon: DrawableResource,
    unit : String = "",
    onValueChange: (Float) -> Unit,
    onValueChangeFinished: () -> Unit
) {
    Row(
        Modifier.padding(horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier.size(40.dp),
            painter = painterResource(icon),
            contentDescription = "paramIcon",
            tint = MaterialTheme.colorScheme.onSecondaryContainer
        )
        Spacer(Modifier.padding(horizontal = 10.dp))
        Column(verticalArrangement = Arrangement.Center){
            Slider(
                value = value,
                valueRange = min..max,

                onValueChange = {
                    onValueChange.invoke(it)
                },
                onValueChangeFinished = {
                    onValueChangeFinished.invoke()
                }
            )
            Text(text = value.toInt().toString() + unit)
        }
    }
}