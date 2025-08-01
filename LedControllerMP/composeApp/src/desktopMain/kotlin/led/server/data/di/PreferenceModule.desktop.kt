package led.server.data.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import led.server.data.datasource.createDataStore
import led.server.data.datasource.dataStoreFileName

actual fun provideDataStore(platformParameters: PlatformParameters): DataStore<Preferences> {
    return createDataStore { dataStoreFileName }
}