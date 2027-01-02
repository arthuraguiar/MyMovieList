package br.com.mymovieslist.dataremote.network.datasource

import br.com.extensions.flowOf
import br.com.mymovieslist.dataremote.Secrets
import br.com.mymovieslist.dataremote.network.datasource.model.LoginRequest
import br.com.mymovieslist.dataremote.network.datasource.model.LoginResponse
import br.com.mymovieslist.dataremote.network.datasource.model.RefreshSessionRequest
import br.com.mymovieslist.dataremote.network.datasource.model.RefreshSessionResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.flow.Flow

private const val LOGIN_URL = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword"
private const val REFRESH_URL = "https://securetoken.googleapis.com/v1/token"

internal class AuthDataSourceImpl(
    private val httpClient: HttpClient,
) : AuthDataSource {

    override fun login(email: String, password: String): Flow<String> = flowOf {
        post(LOGIN_URL, LoginRequest(email, password, returnSecureToken = true))
            .body<LoginResponse>()
            .refreshToken
    }

    override fun refreshSession(refreshToken: String): Flow<String> = flowOf {
        post(REFRESH_URL, RefreshSessionRequest("refresh_token", refreshToken))
            .body<RefreshSessionResponse>()
            .refreshToken
    }

    private suspend inline fun <reified T> post(url: String, request: T): HttpResponse =
        httpClient.post(url) {
            parameter("key", Secrets.FIREBASE_API_KEY)
            contentType(ContentType.Application.Json)
            setBody(request)
        }
}
