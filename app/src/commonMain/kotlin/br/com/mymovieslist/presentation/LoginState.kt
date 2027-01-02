package br.com.mymovieslist.presentation

import br.com.mymovieslist.core.viewmodel.state.ScreenState

data class LoginState(
    val isLoading: Boolean = false,
    val error: LoginError? = null,
) : ScreenState

enum class LoginError { INVALID_CREDENTIALS, UNAVAILABLE }
