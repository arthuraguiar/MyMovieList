package br.com.mymovieslist.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import br.com.domain.repository.AuthRepository
import br.com.extensions.RequestExceptions
import br.com.mymovieslist.core.viewmodel.BaseViewModel
import br.com.mymovieslist.presentation.LoginError
import br.com.mymovieslist.presentation.LoginState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

private const val BAD_REQUEST = 400

internal class LoginViewModel(
    private val authRepository: AuthRepository,
    private val dispatcher: CoroutineDispatcher,
) : BaseViewModel<LoginState>(LoginState()) {

    fun onLogin(email: String, password: String) {
        if (screenState.value.isLoading) return
        setState { LoginState(isLoading = true) }
        viewModelScope.launch {
            authRepository.login(email.trim(), password)
                .flowOn(dispatcher)
                .catch { error -> setState { LoginState(error = error.toLoginError()) } }
                .collect { setState { LoginState() } }
        }
    }

    // Firebase answers 400 for a wrong email or password.
    private fun Throwable.toLoginError() =
        if (this is RequestExceptions.HttpError && code == BAD_REQUEST) {
            LoginError.INVALID_CREDENTIALS
        } else {
            LoginError.UNAVAILABLE
        }
}
