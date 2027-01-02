package br.com.mymovieslist.data.repository

import br.com.domain.repository.AuthRepository
import br.com.mymovieslist.data.session.SessionStorage
import br.com.mymovieslist.dataremote.network.datasource.AuthDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

internal class AuthRepositoryImpl(
    private val authDataSource: AuthDataSource,
    private val sessionStorage: SessionStorage,
) : AuthRepository {

    private val loggedIn = MutableStateFlow(sessionStorage.refreshToken != null)
    override val isLoggedIn: StateFlow<Boolean> = loggedIn

    override fun login(email: String, password: String): Flow<Unit> =
        authDataSource.login(email, password).map { openSession(it) }

    override fun restoreSession(refreshToken: String): Flow<Unit> =
        authDataSource.refreshSession(refreshToken).map { openSession(it) }

    override fun logout() {
        sessionStorage.refreshToken = null
        loggedIn.value = false
    }

    private fun openSession(refreshToken: String) {
        sessionStorage.refreshToken = refreshToken
        loggedIn.value = true
    }
}
