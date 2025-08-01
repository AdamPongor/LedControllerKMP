package led.server.data.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import led.server.data.datasource.createDataStore
import led.server.data.datasource.dataStoreFileName

fun createDataStore(context: Context): DataStore<Preferences> = createDataStore(
    producePath = { context.filesDir.resolve(dataStoreFileName).absolutePath }
)

actual fun provideDataStore(platformParameters: PlatformParameters): DataStore<Preferences> {
    return createDataStore(platformParameters.context)
}