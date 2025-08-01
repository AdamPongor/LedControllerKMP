package led.server.data.datasource

import io.ktor.client.statement.HttpResponse
import led.server.data.util.Param

interface LedRepository {
    suspend fun Update(vararg p: Param, URL: String) : HttpResponse
}