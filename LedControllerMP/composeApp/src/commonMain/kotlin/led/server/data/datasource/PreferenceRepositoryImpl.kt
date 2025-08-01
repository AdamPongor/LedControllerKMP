package led.server.data.datasource

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

internal const val dataStoreFileName = "settings.preferences_pb"

fun createDataStore(producePath: () -> String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { producePath().toPath() }
    )

class PreferenceRepositoryImpl(
    private val dataStore: DataStore<Preferences>
): PreferenceRepository {

    override fun <T> getKey(key: Preferences.Key<T>): Flow<T?> {
        return dataStore.data
            .map { preferences ->
                preferences[key]
            }.distinctUntilChanged()
    }

    override suspend fun <T> setKey(key: Preferences.Key<T>, value: T) {
        dataStore.edit { preferences ->
            preferences[key] = value
        }
    }
}

