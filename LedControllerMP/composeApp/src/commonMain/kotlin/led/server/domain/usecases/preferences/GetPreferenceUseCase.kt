package led.server.domain.usecases.preferences

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow
import led.server.data.datasource.PreferenceRepository

class GetPreferenceUseCase(
    val repository: PreferenceRepository
) {
    operator fun <T> invoke(key: Preferences.Key<T>): Flow<T?> {
        return repository.getKey(key)
    }
}