package br.com.mymovieslist.presentation

import br.com.CoroutinesTestRule
import br.com.domain.repository.AuthRepository
import br.com.extensions.RequestExceptions
import br.com.mymovieslist.presentation.viewmodel.LoginViewModel
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import kotlin.test.Test
import kotlin.test.assertEquals

@ExperimentalCoroutinesApi
internal class LoginViewModelTest {

    @get: Rule
    val coroutinesTestRule = CoroutinesTestRule()
    private val repository: AuthRepository = mockk()

    private fun stateAfterLogin(result: Flow<Unit>): LoginState {
        every { repository.login("a@b.c", "pass") } returns result
        val viewModel = LoginViewModel(repository, coroutinesTestRule.standardTestDispatcher)
        runTest(coroutinesTestRule.standardTestDispatcher) {
            viewModel.onLogin(" a@b.c ", "pass")
            assertEquals(LoginState(isLoading = true), viewModel.screenState.value)
            advanceUntilIdle()
        }
        return viewModel.screenState.value
    }

    @Test
    fun `onLogin should clear the state on success`() {
        assertEquals(LoginState(), stateAfterLogin(flowOf(Unit)))
    }

    @Test
    fun `onLogin should tell wrong credentials from other failures`() {
        assertEquals(
            LoginState(error = LoginError.INVALID_CREDENTIALS),
            stateAfterLogin(flow { throw RequestExceptions.HttpError("", 400) })
        )
        assertEquals(
            LoginState(error = LoginError.UNAVAILABLE),
            stateAfterLogin(flow { throw RequestExceptions.NoConnectionException() })
        )
    }
}
