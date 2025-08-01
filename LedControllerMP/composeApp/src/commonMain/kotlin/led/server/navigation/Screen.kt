package led.server.navigation

sealed class Screen(val route: String) {
    data object Control : Screen("control")
    data object Settings : Screen("settings")
}