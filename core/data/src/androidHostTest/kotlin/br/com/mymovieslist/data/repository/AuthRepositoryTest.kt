package br.com.mymovieslist.data.repository

import br.com.extensions.RequestExceptions
import br.com.mymovieslist.data.session.SessionStorage
import br.com.mymovieslist.dataremote.network.datasource.AuthDataSource
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

internal class AuthRepositoryTest {

    private val dataSource: AuthDataSource = mockk()
    private val storage = object : SessionStorage {
        override var refreshToken: String? = null
    }

    @Test
    fun `login should store the session and logout should clear it`() = runTest {
        every { dataSource.login("a@b.c", "pass") } returns flowOf("refresh")
        val repository = AuthRepositoryImpl(dataSource, storage)
        assertFalse(repository.isLoggedIn.value)

        repository.login("a@b.c", "pass").collect()
        assertTrue(repository.isLoggedIn.value)
        assertEquals("refresh", storage.refreshToken)

        repository.logout()
        assertFalse(repository.isLoggedIn.value)
        assertNull(storage.refreshToken)
    }

    @Test
    fun `a stored session should survive a restart`() {
        storage.refreshToken = "refresh"
        assertTrue(AuthRepositoryImpl(dataSource, storage).isLoggedIn.value)
    }

    @Test
    fun `restoreSession should not open a session that Firebase rejects`() = runTest {
        every { dataSource.refreshSession("fake") } returns flow { throw RequestExceptions.GenericError() }
        val repository = AuthRepositoryImpl(dataSource, storage)

        repository.restoreSession("fake").catch { }.collect()

        assertFalse(repository.isLoggedIn.value)
        assertNull(storage.refreshToken)
    }
}
