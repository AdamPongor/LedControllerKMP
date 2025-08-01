package led.server.feature.di

import led.server.feature.control.ControlViewModel
import led.server.feature.extraLightingMode.empty.EmptyViewModel
import led.server.feature.extraLightingMode.sparkle.SparkleViewModel
import led.server.feature.favorites.FavoritesViewModel
import led.server.feature.lightingMode.fade.FadeViewModel
import led.server.feature.lightingMode.pulse.PulseViewModel
import led.server.feature.lightingMode.solid.SolidViewModel
import led.server.feature.lightingMode.wave.WaveViewModel
import led.server.feature.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun ViewModelModule() = module {
    viewModel {
        ControlViewModel(
            LedOperations = get(),
            favoriteOperations = get(),
            favStore = get(),
            preferenceUseCases = get()
        )
    }
    viewModel {
        EmptyViewModel(
            favStore = get()
        )
    }
    viewModel {
        SparkleViewModel(
            ledUseCases = get(),
            favStore = get()
        )
    }
    viewModel {
        FadeViewModel(
            ledUseCases = get(),
            favStore = get()
        )
    }
    viewModel {
        PulseViewModel(
            ledUseCases = get(),
            favStore = get()
        )
    }
    viewModel {
        SolidViewModel(
            ledUseCases = get(),
            favStore = get()
        )
    }
    viewModel {
        WaveViewModel(
            ledUseCases = get(),
            favStore = get(),
            preferenceUseCases = get()
        )
    }
    viewModel {
        FavoritesViewModel(
            favoritesUseCases = get()
        )
    }
    viewModel {
        SettingsViewModel(
            preferenceUseCases = get(),
            ledUseCases = get()
        )
    }
}