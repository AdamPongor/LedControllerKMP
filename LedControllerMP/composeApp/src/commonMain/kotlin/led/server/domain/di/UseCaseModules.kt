package led.server.domain.di

import org.koin.dsl.module

val UseCaseModules = module {
    includes(
        favoriteUseCasesModule,
        ledUseCasesModule,
        preferencesUseCaseModule
    )
}