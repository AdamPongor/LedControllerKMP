package led.server.feature.lightingMode.fade

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import led.server.ui.common.TransparentElevatedCard
import led.server.ui.common.control.ParamSlider
import led.server.ui.dialog.ColorSelectDialog
import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.istockphoto_1218473959_612x612
import ledserver.composeapp.generated.resources.rainbow_gradient_fully_saturated
import ledserver.composeapp.generated.resources.time
import ledserver.composeapp.generated.resources.twotone_delete_outline_24
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalStdlibApi::class)
@Composable
fun FadeFunction(
    title: String,
    showSaveButton: Boolean = true,
    onSave: () -> Unit,
    viewModel: FadeViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.UpdateAll()
    }

    val boxHeight = 50.dp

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
                ParamSlider(
                    value = state.fadeData.stepsFloat,
                    min = 1f,
                    max = 200f,
                    icon = Res.drawable.time,
                    onValueChange = { value ->
                        viewModel.onEvent(FadeEvent.ChangeStepsFloat(value))
                    },
                    onValueChangeFinished = {
                        viewModel.onEvent(FadeEvent.UpdateSteps)
                    }
                )
            }
            TransparentElevatedCard {
                Column(
                    verticalArrangement = Arrangement.Center
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (state.fadeData.fadeOptionIndex == 0),
                                onClick = {
                                    viewModel.onEvent(FadeEvent.ChangeOptionIndex(0))
                                    viewModel.onEvent(FadeEvent.UpdateRandomParams)
                                }),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        RadioButton(
                            selected = (state.fadeData.fadeOptionIndex == 0),
                            onClick = {
                                viewModel.onEvent(FadeEvent.ChangeOptionIndex(0))
                                viewModel.onEvent(FadeEvent.UpdateRandomParams)
                            },
                            colors = RadioButtonDefaults.colors().copy(
                                selectedColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                unselectedColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                        )
                        Spacer(Modifier.padding(horizontal = 10.dp))
                        Text(
                            text = "Random"
                        )
                    }
                    Image(
                        modifier = Modifier
                            .padding(horizontal = 10.dp)
                            .padding(bottom = 10.dp)
                            .height(boxHeight)
                            .fillMaxWidth()
                            .clip(shape = RoundedCornerShape(5.dp))
                            .border(
                                BorderStroke(1.dp, MaterialTheme.colorScheme.onSecondaryContainer),
                                RoundedCornerShape(5.dp)
                            ),
                        painter = painterResource(Res.drawable.istockphoto_1218473959_612x612),
                        contentDescription = "random",
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSecondaryContainer),
                        contentScale = ContentScale.FillWidth,

                        )
                }
            }
            TransparentElevatedCard {
                Column(
                    verticalArrangement = Arrangement.Center
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (state.fadeData.fadeOptionIndex == 1),
                                onClick = {
                                    viewModel.onEvent(FadeEvent.ChangeOptionIndex(1))
                                    viewModel.onEvent(FadeEvent.UpdateRainbowParams)
                                }),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        RadioButton(
                            selected = (state.fadeData.fadeOptionIndex == 1),
                            onClick = {
                                viewModel.onEvent(FadeEvent.ChangeOptionIndex(1))
                                viewModel.onEvent(FadeEvent.UpdateRainbowParams)
                            },
                            colors = RadioButtonDefaults.colors().copy(
                                selectedColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                unselectedColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                        )
                        Spacer(Modifier.padding(horizontal = 10.dp))
                        Text(
                            text = "Rainbow"
                        )
                    }
                    Image(
                        modifier = Modifier
                            .padding(horizontal = 10.dp)
                            .padding(bottom = 10.dp)
                            .height(boxHeight)
                            .fillMaxWidth()
                            .clip(shape = RoundedCornerShape(5.dp))
                            .border(
                                BorderStroke(1.dp, MaterialTheme.colorScheme.onSecondaryContainer),
                                RoundedCornerShape(5.dp)
                            ),
                        painter = painterResource(Res.drawable.rainbow_gradient_fully_saturated),
                        contentDescription = "rainbow",
                        contentScale = ContentScale.FillWidth,

                        )
                }
            }
            TransparentElevatedCard {
                Column {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (state.fadeData.fadeOptionIndex == 2),
                                onClick = {
                                    viewModel.onEvent(FadeEvent.ChangeOptionIndex(2))
                                    viewModel.onEvent(FadeEvent.UpdateCustomParams)
                                }),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        RadioButton(
                            selected = (state.fadeData.fadeOptionIndex == 2),
                            onClick = {
                                viewModel.onEvent(FadeEvent.ChangeOptionIndex(2))
                                viewModel.onEvent(FadeEvent.UpdateCustomParams)
                            },
                            colors = RadioButtonDefaults.colors().copy(
                                selectedColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                unselectedColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                        )
                        Spacer(Modifier.padding(horizontal = 10.dp))
                        Text(
                            text = "Custom"
                        )
                    }
                    repeat(state.fadeData.colors.size) { index ->
                        Row(
                            Modifier.padding(horizontal = 10.dp).padding(bottom = 10.dp).fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.End,
                        )
                        {
//                            Text(
//                                text = "#" + state.fadeData.colors[index].toArgb().toHexString().substring(2, 8)
//                                    .uppercase(),
//                                color = state.fadeData.colors[index]
//                            )
//                            Spacer(Modifier.padding(horizontal = 5.dp))
                            Box(modifier = Modifier
                                .weight(1f)
                                .height(boxHeight)
                                .clip(shape = RoundedCornerShape(5.dp))
                                .background(state.fadeData.colors[index])
                                .clickable {
                                    viewModel.onEvent(FadeEvent.ChangeColorIndex(index))
                                    viewModel.onEvent(FadeEvent.ChangeColorPickerDialog(true))
                                }
                            )
                            Spacer(Modifier.padding(horizontal = 5.dp))
                            FilledIconButton(
                                modifier = Modifier.size(boxHeight),
                                shape = RoundedCornerShape(5.dp),
                                enabled = (state.fadeData.colors.size > 2),
                                colors = IconButtonDefaults.iconButtonColors().copy(
                                    containerColor = MaterialTheme.colorScheme.onSecondaryContainer
                                ),
                                onClick = {
                                    if (state.fadeData.colors.size > 2) {
                                        viewModel.onEvent(FadeEvent.ChangeOptionIndex(2))
                                        val newList = state.fadeData.colors.toMutableList()
                                        newList.removeAt(index)
                                        viewModel.onEvent(FadeEvent.ChangeColors(newList))
                                        viewModel.onEvent(FadeEvent.UpdateCustomParams)
                                    }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(Res.drawable.twotone_delete_outline_24),
                                    contentDescription = "Delete",
                                    tint = MaterialTheme.colorScheme.secondaryContainer
                                )
                            }
                        }
                        if (index == state.fadeData.colors.size - 1 && state.fadeData.colors.size < 10) {
                            Button(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 10.dp)
                                    .padding(horizontal = 10.dp)
                                    .height(boxHeight),
                                shape = RoundedCornerShape(5.dp),
                                onClick = {
                                    viewModel.onEvent(FadeEvent.ChangeOptionIndex(2))
                                    if (state.fadeData.colors.size < 10) {
                                        val newList = state.fadeData.colors.toMutableList()
                                        newList.add(Color.White)
                                        viewModel.onEvent(FadeEvent.ChangeColors(newList))
                                        viewModel.onEvent(FadeEvent.UpdateCustomParams)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors().copy(
                                    containerColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            ) {
                                Icon(
                                    //imageVector = Icons.Outlined.AddBox,
                                    imageVector = Icons.Outlined.Add,
                                    contentDescription = "Add",
                                    tint = MaterialTheme.colorScheme.secondaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (state.fadeData.showColorPicker) {
        ColorSelectDialog(
            initialColor = state.fadeData.colors[state.fadeData.selectedColorIndex],
            onSubmitButtonClick = { color ->
                viewModel.onEvent(FadeEvent.ChangeOptionIndex(2))
                val newList = state.fadeData.colors.toMutableList()
                newList[state.fadeData.selectedColorIndex] = color
                viewModel.onEvent(FadeEvent.ChangeColors(newList))
                viewModel.onEvent(FadeEvent.UpdateCustomParams)
            },
            onDismissRequest = {viewModel.onEvent(FadeEvent.ChangeColorPickerDialog(false))}

        )
    }
}