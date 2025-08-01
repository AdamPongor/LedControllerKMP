package led.server.domain.usecases.led

import kotlinx.coroutines.flow.first
import led.server.data.datasource.LedRepository
import led.server.data.datasource.PreferenceRepository
import led.server.data.util.Param

class UpdateServerUseCase(
    private val ledrepository: LedRepository,
    private val preferenceRepository: PreferenceRepository
) {
    suspend operator fun invoke(vararg params: Param): Result<Nothing?> {
        return try {
            val ip = preferenceRepository.getKey(PreferenceRepository.IP).first() ?: ""
            ledrepository.Update(*params, URL = ip)
            Result.success(null)
        } catch (e: Exception){
            Result.failure(e)
        }
    }
}