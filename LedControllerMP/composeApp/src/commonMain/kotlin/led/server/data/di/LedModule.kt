package led.server.data.di

import led.server.data.datasource.LedRepository
import led.server.data.datasource.LedRepositoryHTTPImpl
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun LedModule(): Module = module {
    singleOf(::LedRepositoryHTTPImpl) bind LedRepository::class
}