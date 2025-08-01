package led.server.data.datasource

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.buildUrl
import io.ktor.http.contentType
import io.ktor.http.path
import led.server.data.util.Param


class LedRepositoryHTTPImpl (): LedRepository{
    private val client = HttpClient()

    override suspend fun Update(vararg p: Param, URL: String) : HttpResponse {
        val builder = StringBuilder()

        p.forEach { arg ->
            builder.append("${arg.name}=${arg.value}&")
        }

        val request = buildUrl {
            protocol = URLProtocol.HTTP
            host = URL
            path("?$builder")
        }

        val response = client.get(request){
            contentType(ContentType.Application.Json)
        }
        return response.body()
    }
}