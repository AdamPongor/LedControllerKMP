package led.server.domain.usecases.preferences

import androidx.datastore.preferences.core.Preferences
import led.server.data.datasource.PreferenceRepository

class SetPreferenceUseCase(
    val repository: PreferenceRepository
) {
    suspend operator fun <T> invoke(key: Preferences.Key<T>, value: T) {
        repository.setKey(key, value)
    }
}