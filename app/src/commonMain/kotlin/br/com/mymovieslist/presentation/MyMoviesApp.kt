package br.com.mymovieslist.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import br.com.domain.repository.AuthRepository
import br.com.mymovielist.theme.MyMoviesTheme
import br.com.mymovieslist.presentation.login.LoginRoute
import br.com.mymovieslist.presentation.navigation.AppNavHost
import br.com.mymovieslist.presentation.navigation.BottomNavigation
import mymovieslist.app.generated.resources.Res
import mymovieslist.app.generated.resources.log_out
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun MyMoviesApp(authRepository: AuthRepository = koinInject()) {
    val isLoggedIn by authRepository.isLoggedIn.collectAsStateWithLifecycle()

    MyMoviesTheme {
        if (isLoggedIn) {
            LoggedInApp(logout = authRepository::logout)
        } else {
            LoginRoute(koinViewModel())
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LoggedInApp(logout: () -> Unit) {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(title = {}, actions = { LogoutButton(logout) })
        },
        bottomBar = {
            BottomNavigation(navController)
        }
    ) { innerPadding ->
        AppNavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navController
        )
    }
}

@Composable
private fun LogoutButton(logout: () -> Unit) {
    TextButton(onClick = logout) {
        Text(stringResource(Res.string.log_out))
    }
}
