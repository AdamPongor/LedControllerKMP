package led.server

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import led.server.navigation.NavGraph
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {

    MaterialTheme {
        NavGraph()
    }
}