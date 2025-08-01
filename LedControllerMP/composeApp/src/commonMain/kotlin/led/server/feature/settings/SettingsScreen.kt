package led.server.feature.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import led.server.ui.common.TransparentElevatedCard
import led.server.ui.common.dualRadialGradientBackground
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                    titleContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    actionIconContentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                title = {
                    Text("Settings")
                },
                navigationIcon = {
                    IconButton(modifier = Modifier.fillMaxHeight(), onClick = onBack) {
                        Icon(
                            modifier = Modifier.fillMaxHeight(),
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "nav back"
                        )
                    }
                },
            )
        }
    ){ innerPadding ->

        Box(
            modifier = Modifier.fillMaxSize().dualRadialGradientBackground()
        ){
            Column(modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
            ){
                TransparentElevatedCard {
                    Text(
                        text = "Networking",
                        modifier = Modifier
                            .padding(start = 16.dp, top = 10.dp),
                        textAlign = TextAlign.Center,
                    )
                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        value = state.settingsData.ip,
                        onValueChange = {
                            viewModel.onEvent(SettingsEvent.ChangeIP(it))
                        },
                        label = { Text("Server IP address") },
                        visualTransformation = VisualTransformation.None,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri)
                    )
                }
                TransparentElevatedCard {
                    Text(
                        text = "LEDs",
                        modifier = Modifier
                            .padding(start = 16.dp, top = 10.dp),
                        textAlign = TextAlign.Center,
                    )

                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        value = state.settingsData.leds,
                        onValueChange = {

                            viewModel.onEvent(SettingsEvent.ChangeLeds(it.text))

                        },
                        label = { Text("Number of LEDs") },
                        visualTransformation = VisualTransformation.None,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        keyboardActions = KeyboardActions(
                            onAny = {
                                //if (it.isEmpty())
                            }
                        )
                    )

                    OutlinedTextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        value = state.settingsData.refreshRate,
                        onValueChange = {

                            viewModel.onEvent(SettingsEvent.ChangeRefreshRate(it.text))

                        },
                        label = { Text("LED refresh rate") },
                        visualTransformation = VisualTransformation.None,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }
            }
        }
    }
}