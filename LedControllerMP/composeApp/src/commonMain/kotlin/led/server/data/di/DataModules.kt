package led.server.data.di

import org.koin.dsl.module

fun DataModules(platformParameters: PlatformParameters) = module {
    includes(
        FavoritesModule(platformParameters),
        PreferenceModule(platformParameters),
        LedModule()
    )
}