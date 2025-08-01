package led.server.feature.lightingMode.solid

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import led.server.ui.common.TransparentElevatedCard
import led.server.ui.common.control.ColorPicker
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SolidFunction(
    title: String,
    showSaveButton: Boolean = true,
    onSave: () -> Unit,
    viewModel: SolidViewModel = koinViewModel()
){
    val state by viewModel.state.collectAsStateWithLifecycle()

    val colors = listOf(
        Color.Red, Color.Green, Color.Blue, Color.White,
        Color.Magenta, Color.Yellow, Color.Cyan, Color.Black,
        Color(255, 100, 0), Color(80, 255, 0), Color(0, 255, 80), Color(128, 0, 255)
    )

    LaunchedEffect(Unit) {
        viewModel.UpdateAll()
    }

    LazyColumn(
        modifier = Modifier.fillMaxHeight()
    ) {
        item {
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
                    if (showSaveButton) {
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
                    initialColor = state.solidData.color,
                    controller = state.solidData.colorPickerController!!,
                    onColorChanged = { colorEnvelope ->
                        viewModel.onEvent(SolidEvent.ChangeColor(colorEnvelope))
                    }
                )
            }

            TransparentElevatedCard {
                val itemsPerRow = 4
                val rows = colors.chunked(itemsPerRow)

                Column(modifier = Modifier.fillMaxWidth().padding(5.dp)) {
                    rows.forEach { rowColors ->
                        Row(modifier = Modifier.fillMaxWidth()) {
                            rowColors.forEach { color ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .padding(5.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(color)
                                        .clickable {
                                            state.solidData.colorPickerController!!.selectByColor(color, true)
                                        }
                                )
                            }
                            // Fill empty spaces in the last row
                            if (rowColors.size < itemsPerRow) {
                                repeat(itemsPerRow - rowColors.size) {
                                    Spacer(modifier = Modifier.weight(1f).aspectRatio(1f).padding(5.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}