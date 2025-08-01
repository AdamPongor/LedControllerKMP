package led.server.navigation

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import led.server.feature.control.ControlScreen
import led.server.feature.settings.SettingsScreen

@Composable
fun NavGraph(navcontroller: NavHostController = rememberNavController()) {
    NavHost(
        navController = navcontroller,
        startDestination = Screen.Control.route,
        enterTransition = { slideInHorizontally(initialOffsetX = {it}) },
        exitTransition = { slideOutHorizontally() + fadeOut() },
        popEnterTransition = { slideInHorizontally() + fadeIn(animationSpec = spring(stiffness = -Spring.StiffnessMediumLow)) },
        popExitTransition = { slideOutHorizontally(targetOffsetX = {it}) }
    ) {
        composable (Screen.Settings.route) {
            SettingsScreen(
                onBack = { navcontroller.popBackStack() }
            )
        }
        composable (Screen.Control.route) {
            ControlScreen (
                onSettings = {
                    navcontroller.navigate(Screen.Settings.route)
                }
            )
        }
    }
}