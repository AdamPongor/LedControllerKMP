package led.server.domain.usecases.preferences

import led.server.data.datasource.PreferenceRepository

class PreferenceUseCases(
    val preferenceRepository: PreferenceRepository,
    val setPreferenceUseCase: SetPreferenceUseCase,
    val getPreferenceUseCase: GetPreferenceUseCase
)