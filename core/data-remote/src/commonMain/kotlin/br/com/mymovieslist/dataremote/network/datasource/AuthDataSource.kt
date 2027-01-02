package br.com.mymovieslist.dataremote.network.datasource

import kotlinx.coroutines.flow.Flow

/** Both calls emit the refresh token of the session that Firebase opened. */
interface AuthDataSource {
    fun login(email: String, password: String): Flow<String>

    fun refreshSession(refreshToken: String): Flow<String>
}
