package led.server.data.datasource

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow

interface PreferenceRepository {

    fun <T> getKey(key: Preferences.Key<T>): Flow<T?>

    suspend fun <T> setKey(key: Preferences.Key<T>, value: T)

    companion object {
        val IP = stringPreferencesKey("URL_KEY")
        val NUM_LEDS = intPreferencesKey("NUM_LEDS_KEY")
        val LED_REF_RATE = intPreferencesKey("REF_RATE_KEY")
    }
}