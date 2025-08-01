package led.server.data.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import led.server.data.datasource.PreferenceRepository
import led.server.data.datasource.PreferenceRepositoryImpl
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect fun provideDataStore(platformParameters: PlatformParameters): DataStore<Preferences>

fun PreferenceModule(platformParameters: PlatformParameters): Module = module {
     single<DataStore<Preferences>> {
            provideDataStore(platformParameters)
     }
     singleOf(::PreferenceRepositoryImpl) bind PreferenceRepository::class
}