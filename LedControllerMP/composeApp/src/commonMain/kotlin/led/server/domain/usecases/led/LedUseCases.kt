package led.server.domain.usecases.led

import led.server.data.datasource.LedRepository

class LedUseCases (
    val ledRepository: LedRepository,
    val updateServer: UpdateServerUseCase
)