package br.com.mymovieslist.dataremote.datasource

import app.cash.turbine.test
import br.com.extensions.RequestExceptions
import br.com.mymovieslist.dataremote.network.datasource.AuthDataSourceImpl
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.toByteArray
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

internal class AuthDataSourceTest {

    private var sentBody = ""

    private fun dataSource(content: String, status: HttpStatusCode = HttpStatusCode.OK): AuthDataSourceImpl {
        val engine = MockEngine { request ->
            sentBody = request.body.toByteArray().decodeToString()
            respond(content, status, headersOf(HttpHeaders.ContentType, "application/json"))
        }
        return AuthDataSourceImpl(
            HttpClient(engine) {
                expectSuccess = true
                install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
            }
        )
    }

    @Test
    fun `login should send the credentials and emit the refresh token`() = runTest {
        dataSource("""{"idToken":"id","refreshToken":"refresh"}""").login("a@b.c", "pass").test {
            assertEquals("refresh", awaitItem())
            awaitComplete()
        }
        assertEquals("""{"email":"a@b.c","password":"pass","returnSecureToken":true}""", sentBody)
    }

    @Test
    fun `refreshSession should exchange the token and emit the new one`() = runTest {
        dataSource("""{"id_token":"id","refresh_token":"new"}""").refreshSession("old").test {
            assertEquals("new", awaitItem())
            awaitComplete()
        }
        assertEquals("""{"grant_type":"refresh_token","refresh_token":"old"}""", sentBody)
    }

    @Test
    fun `login should fail with the status code when Firebase rejects it`() = runTest {
        dataSource("{}", HttpStatusCode.BadRequest).login("a@b.c", "wrong").test {
            assertEquals(400, (awaitError() as RequestExceptions.HttpError).code)
        }
    }
}
