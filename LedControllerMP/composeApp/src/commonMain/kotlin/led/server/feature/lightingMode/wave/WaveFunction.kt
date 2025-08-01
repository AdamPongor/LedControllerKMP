package led.server.feature.lightingMode.wave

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
import ledserver.composeapp.generated.resources.amplitude
import ledserver.composeapp.generated.resources.time
import ledserver.composeapp.generated.resources.wavelength
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun WaveFunction (
    title: String,
    showSaveButton: Boolean = true,
    onSave: () -> Unit,
    viewModel: WaveViewModel = koinViewModel(),
){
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
                if (showSaveButton){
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
            }
            ColorPicker (
                initialColor = state.waveData.color,
                controller = state.waveData.colorPickerController!!,
                onColorChanged = { colorEnvelope ->
                    viewModel.onEvent(WaveEvent.ChangeColor(colorEnvelope))
                }
            )
        }

        TransparentElevatedCard {
            Spacer(Modifier.padding(5.dp))
            ParamSlider(
                value = state.waveData.stepsFloat,
                min = 0f,
                max = 300f,
                icon = Res.drawable.time,
                onValueChange = {
                    viewModel.onEvent(WaveEvent.ChangeStepsFloat(it))
                },
                onValueChangeFinished = {
                    viewModel.onEvent(WaveEvent.UpdateSteps)
                }
            )
            ParamRangeSlider(
                range = state.waveData.range,
                min = 0f,
                max = 255f,
                icon = Res.drawable.amplitude,
                onValueChange = {
                    viewModel.onEvent(WaveEvent.ChangeAmpRange(it))
                },
                onValueChangeFinished = {
                    viewModel.onEvent(WaveEvent.UpdateAmp)
                }
            )
            ParamSlider(
                value = state.waveData.wave,
                min = 0f,
                max = (state.maxNum * 2 ).toFloat(),
                icon = Res.drawable.wavelength,
                onValueChange = {
                    viewModel.onEvent(WaveEvent.ChangeWavelength(it))
                },
                onValueChangeFinished = {
                    viewModel.onEvent(WaveEvent.UpdateWave)
                }
            )
            Spacer(Modifier.padding(5.dp))
        }
    }}
}