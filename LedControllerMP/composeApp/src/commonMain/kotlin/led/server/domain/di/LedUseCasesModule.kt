package led.server.domain.di

import led.server.domain.usecases.led.LedUseCases
import led.server.domain.usecases.led.UpdateServerUseCase
import org.koin.dsl.module

val ledUseCasesModule = module {

    // Provide UpdateServerUseCase
    single {
        UpdateServerUseCase(
            ledrepository = get(),
            preferenceRepository = get()
        )
    }

    // Provide LedUseCases
    single {
        LedUseCases(
            ledRepository = get(),
            updateServer = get()
        )
    }
}