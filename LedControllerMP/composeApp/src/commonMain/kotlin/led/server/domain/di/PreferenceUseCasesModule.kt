package led.server.domain.di

import led.server.domain.usecases.preferences.GetPreferenceUseCase
import led.server.domain.usecases.preferences.PreferenceUseCases
import led.server.domain.usecases.preferences.SetPreferenceUseCase
import org.koin.dsl.module

val preferencesUseCaseModule = module {

    // Provide SetPreferenceUseCase
    single {
        SetPreferenceUseCase(
            repository = get()
        )
    }

    // Provide GetPreferenceUseCase
    single {
        GetPreferenceUseCase(
            repository = get()
        )
    }

    // Provide PreferenceUseCases
    single {
        PreferenceUseCases(
            preferenceRepository = get(),
            setPreferenceUseCase = get(),
            getPreferenceUseCase = get()
        )
    }
}