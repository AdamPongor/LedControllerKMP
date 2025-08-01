package led.server.feature.extraLightingMode.sparkle

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import led.server.ui.common.TransparentElevatedCard
import led.server.ui.common.control.ColorPicker
import led.server.ui.common.control.ParamRangeSlider
import led.server.ui.common.control.ParamSlider
import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.dice_24
import ledserver.composeapp.generated.resources.outline_auto_awesome_24
import ledserver.composeapp.generated.resources.time
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SparkleFunction(
    title: String,
    onSave: () -> Unit,
    viewModel: SparkleViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.UpdateAll()
    }

    LazyColumn(
        modifier = Modifier.fillMaxHeight()
    ) { item {
        TransparentElevatedCard {
            Box(
                modifier = Modifier.fillMaxWidth().padding(5.dp)
            ) {
                Text(
                    text = title,
                    modifier = Modifier.padding(10.dp).align(Alignment.Center),
                    fontWeight = FontWeight.Medium,
                    fontSize = 25.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                IconButton(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    onClick = {
                        onSave()
                    }
                ) {
                    Icon(
                        modifier = Modifier.size(40.dp),
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Save",
                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
            ColorPicker (
                initialColor = state.sparkleData.color,
                controller = state.sparkleData.colorPickerController!!,
                onColorChanged = { colorEnvelope ->
                    viewModel.onEvent(SparkleEvent.ChangeColor(colorEnvelope))
                }
            )
        }

        TransparentElevatedCard {
            Spacer(Modifier.padding(5.dp))
            ParamSlider(
                value = state.sparkleData.chance,
                min = 0f,
                max = 100f,
                icon = Res.drawable.dice_24,
                unit = "%",
                onValueChange = {
                    viewModel.onEvent(SparkleEvent.ChangeChance(it))
                },
                onValueChangeFinished = {
                    viewModel.onEvent(SparkleEvent.UpdateChance)
                }
            )

            ParamSlider(
                value = state.sparkleData.maxRands,
                min = 0f,
                max = 100f,
                icon = Res.drawable.outline_auto_awesome_24,
                unit = "%",
                onValueChange = {
                    viewModel.onEvent(SparkleEvent.ChangeMaxRands(it))
                },
                onValueChangeFinished = {
                    viewModel.onEvent(SparkleEvent.UpdateMaxRands)
                }
            )

            ParamRangeSlider(
                range = state.sparkleData.randSteps,
                min = 0f,
                max = 300f,
                icon = Res.drawable.time,
                onValueChange = {
                    viewModel.onEvent(SparkleEvent.ChangeRandRange(it))
                },
                onValueChangeFinished = {
                    viewModel.onEvent(SparkleEvent.UpdateRandRange)
                }
            )
            Spacer(Modifier.padding(5.dp))
        }
    }
    }
}