package br.com.domain.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface AuthRepository {
    val isLoggedIn: StateFlow<Boolean>

    fun login(email: String, password: String): Flow<Unit>

    /** Opens a session from a Firebase refresh token, after Firebase accepts it. */
    fun restoreSession(refreshToken: String): Flow<Unit>

    fun logout()
}
