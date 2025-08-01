package led.server

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import led.server.data.di.PlatformParameters
import led.server.domain.di.initializeKoin
import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.icon
import org.jetbrains.compose.resources.painterResource

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LedController",
        icon = painterResource(resource = Res.drawable.icon)
    ) {
        initializeKoin(PlatformParameters())
        App()
    }
}