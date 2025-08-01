package led.server.feature.control

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import led.server.data.util.ExtraFunctions
import led.server.data.util.Functions
import led.server.feature.extraLightingMode.empty.EmptyFunction
import led.server.feature.extraLightingMode.sparkle.SparkleFunction
import led.server.feature.favorites.FavoritesScreen
import led.server.feature.lightingMode.fade.FadeFunction
import led.server.feature.lightingMode.pulse.PulseFunction
import led.server.feature.lightingMode.solid.SolidFunction
import led.server.feature.lightingMode.wave.WaveFunction
import led.server.ui.common.dualRadialGradientBackground
import led.server.ui.dialog.SaveFavoriteDialog
import led.server.ui.dialog.SingleSelectDialog
import led.server.ui.model.ScreenOption
import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.baseline_power_settings_new_24
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ControlScreen(
    onSettings: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ControlViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    data class NavigationItem(
        val label: String,
        val icon: ImageVector? = null,
        val onLongClick: (() -> Unit)? = null,
        val onClick: () -> Unit
    )

    val navigationItems = listOf(
        NavigationItem("Settings", Icons.Outlined.Settings) { onSettings() },
        NavigationItem("Extras", Icons.Default.Menu) {
            viewModel.onEvent(ControlEvent.ChangeExtraDialog(true))
        },
        NavigationItem(if (state.controlData.isOn) "On" else "Off", null) {
            viewModel.onEvent(ControlEvent.SwitchPower)
        },
        NavigationItem("Effects", Icons.Default.Menu) {
            viewModel.onEvent(ControlEvent.ChangeDialog(true))
        },
        NavigationItem("Favorites", Icons.Default.FavoriteBorder, onLongClick = {
            viewModel.onEvent(ControlEvent.ChangeSaveDialog(true))
        }) {
            viewModel.onEvent(ControlEvent.ShowFavorites)
        }
    )

    NavigationSuiteScaffold(
        navigationSuiteColors = NavigationSuiteDefaults.colors(
            navigationBarContainerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
            navigationRailContainerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
            navigationDrawerContainerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
            navigationBarContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            navigationRailContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            navigationDrawerContentColor = MaterialTheme.colorScheme.onSecondaryContainer

        ),
        navigationSuiteItems = {
            navigationItems.forEach { item ->
                item(
                    selected = false,
                    onClick = item.onClick,
                    icon = {
                        if (item.icon != null) {
                            Icon(imageVector = item.icon, contentDescription = item.label)
                        } else {
                            Icon(
                                painter = painterResource(Res.drawable.baseline_power_settings_new_24),
                                contentDescription = "Power",
                                tint = if (state.controlData.isOn) LocalContentColor.current else Color.Red
                            )
                        }
                    },
                    label = {
                        Text(
                            text = item.label,
                            color = if (item.label != "Off") LocalContentColor.current else Color.Red
                        )
                    }
                )
            }

        },
    )
    {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize().dualRadialGradientBackground()
        ){
            val isExpandedScreen = maxWidth > 600.dp

            Column(
                modifier = Modifier
                    //.padding(innerPadding)
                    .fillMaxWidth()
                    .background(Color.Transparent),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                when(state.controlData.CurrentScreen){

                    ScreenOption.LIGHTING, ScreenOption.EXTRA -> {

                        if (isExpandedScreen) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    LightingContent(state, viewModel, false)
                                }
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    ExtraContent(state, viewModel)
                                }
                            }
                        } else {
                            when (state.controlData.CurrentScreen) {
                                ScreenOption.LIGHTING -> LightingContent(state, viewModel)
                                ScreenOption.EXTRA -> ExtraContent(state, viewModel)
                                else -> {}
                            }
                        }
                    }
                    ScreenOption.FAVORITES -> {
                        FavoritesScreen(
                            gridLayout = isExpandedScreen,
                            onLoad = {
                                viewModel.loadFavorite(it)
                            }
                        )

                    }
                }
                FavoriteDialog(state, viewModel)
                LightDialog(state, viewModel)
                ExtraDialog(state, viewModel)
            }
        }
    }
}

@Composable
fun FavoriteDialog(state: ControlState, viewModel: ControlViewModel){
    if (state.controlData.showSaveDialog){
        SaveFavoriteDialog(
            title = "Save",
            favoriteEntity = state.controlData.favorite,
            favNames = state.controlData.favNames,
            onChangeName = {
                viewModel.setFavName(it)
            },
            onSubmitButtonClick = {
                viewModel.onEvent(ControlEvent.SaveFavorite)
            },
            onDismissRequest = {
                viewModel.onEvent(ControlEvent.ChangeSaveDialog(false))
            }
        )
    }
}

@Composable
fun LightDialog(state: ControlState, viewModel: ControlViewModel){
    if (state.controlData.showDialog){
        SingleSelectDialog(
            "Lighting mode",
            Functions,
            state.controlData.LightMode,
            onSubmitButtonClick = { value ->
                viewModel.onEvent(ControlEvent.ChangeLightMode(value))
            },
            onDismissRequest = {
                viewModel.onEvent(ControlEvent.ChangeDialog(false))
            }
        )
    }
}

@Composable
fun ExtraDialog(state: ControlState, viewModel: ControlViewModel){
    if (state.controlData.showExtraDialog){
        SingleSelectDialog(
            "Extra effect",
            ExtraFunctions,
            state.controlData.ExtraLightMode,
            onSubmitButtonClick = { value ->
                viewModel.onEvent(ControlEvent.ChangeExtraEffect(value))
            },
            onDismissRequest = {
                viewModel.onEvent(ControlEvent.ChangeExtraDialog(false))
            }
        )
    }
}

@Composable
fun LightingContent(state: ControlState, viewModel: ControlViewModel, showSaveButton: Boolean = true) {
    val title = Functions[state.controlData.LightMode].name

    when(state.controlData.LightMode){
        0 -> WaveFunction(
            title = title,
            showSaveButton = showSaveButton,
            onSave = { viewModel.onEvent(ControlEvent.ChangeSaveDialog(true)) }
        )
        1 -> SolidFunction(
            title = title,
            showSaveButton = showSaveButton,
            onSave = { viewModel.onEvent(ControlEvent.ChangeSaveDialog(true)) }
        )
        2 -> PulseFunction(
            title = title,
            showSaveButton = showSaveButton,
            onSave = { viewModel.onEvent(ControlEvent.ChangeSaveDialog(true)) }
        )
        3 -> FadeFunction(
            title = title,
            showSaveButton = showSaveButton,
            onSave = { viewModel.onEvent(ControlEvent.ChangeSaveDialog(true)) }
        )
        else -> {
            Text(
                text = Functions[state.controlData.LightMode].name,
                modifier = Modifier
                    .padding(10.dp),
                fontWeight = FontWeight.Medium,
                fontSize = 25.sp
            )
        }
    }
}

@Composable
fun ExtraContent(state: ControlState, viewModel: ControlViewModel) {
    val title = ExtraFunctions[state.controlData.ExtraLightMode].name

    when(state.controlData.ExtraLightMode){
        0 -> EmptyFunction(
            others = ExtraFunctions,
            onSave = {
                viewModel.onEvent(ControlEvent.ChangeSaveDialog(true))
            },
            onClick = { value ->
                viewModel.onEvent(ControlEvent.ChangeExtraEffect(value))
            }
        )
        2 -> SparkleFunction(
            title = title,
            onSave = {
                viewModel.onEvent(ControlEvent.ChangeSaveDialog(true))
            }
        )
        else -> {
            Text(
                text = ExtraFunctions[state.controlData.ExtraLightMode].name,
                modifier = Modifier
                    .padding(10.dp),
                fontWeight = FontWeight.Medium,
                fontSize = 25.sp
            )
        }
    }
}