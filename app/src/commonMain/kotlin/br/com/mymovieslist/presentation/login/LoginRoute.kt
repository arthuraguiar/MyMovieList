package br.com.mymovieslist.presentation.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.mymovieslist.presentation.viewmodel.LoginViewModel

@Composable
internal fun LoginRoute(viewModel: LoginViewModel) {
    val state by viewModel.screenState.collectAsStateWithLifecycle()

    LoginScreen(state = state, login = viewModel::onLogin)
}
