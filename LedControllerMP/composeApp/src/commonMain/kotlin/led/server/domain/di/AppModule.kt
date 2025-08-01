package led.server.domain.di

import led.server.data.di.DataModules
import led.server.data.di.PlatformParameters
import led.server.feature.di.ViewModelModule
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun appModule(platformParameters: PlatformParameters) = module {
    includes(
        DataModules(platformParameters),
        UseCaseModules,
        ViewModelModule()
    )
}

fun initializeKoin(platformParameters: PlatformParameters) = startKoin {
    modules(appModule(platformParameters))
}