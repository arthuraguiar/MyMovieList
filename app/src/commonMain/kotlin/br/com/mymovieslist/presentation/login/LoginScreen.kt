package br.com.mymovieslist.presentation.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.mymovielist.theme.MyMoviesTheme
import br.com.mymovieslist.presentation.LoginError
import br.com.mymovieslist.presentation.LoginState
import mymovieslist.app.generated.resources.Res
import mymovieslist.app.generated.resources.email
import mymovieslist.app.generated.resources.invalid_credentials
import mymovieslist.app.generated.resources.log_in
import mymovieslist.app.generated.resources.ops_something_went_wrong
import mymovieslist.app.generated.resources.password
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun LoginScreen(
    state: LoginState,
    login: (email: String, password: String) -> Unit,
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val canSubmit = email.isNotBlank() && password.isNotEmpty() && !state.isLoading
    val submit = { if (canSubmit) login(email, password) }

    LoginLayout {
        EmailField(email) { email = it }
        PasswordField(password, submit) { password = it }
        state.error?.let { LoginErrorMessage(it) }
        Button(modifier = Modifier.fillMaxWidth(), enabled = canSubmit, onClick = submit) {
            Text(stringResource(Res.string.log_in))
        }
    }
}

@Composable
private fun LoginLayout(content: @Composable () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            content()
        }
    }
}

@Composable
private fun EmailField(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(Res.string.email)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            autoCorrectEnabled = false,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
        ),
    )
}

@Composable
private fun PasswordField(value: String, submit: () -> Unit, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(Res.string.password)) },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done,
        ),
        keyboardActions = KeyboardActions(onDone = { submit() }),
    )
}

@Composable
private fun LoginErrorMessage(error: LoginError) {
    val message = when (error) {
        LoginError.INVALID_CREDENTIALS -> Res.string.invalid_credentials
        LoginError.UNAVAILABLE -> Res.string.ops_something_went_wrong
    }
    Text(text = stringResource(message), color = MaterialTheme.colorScheme.error)
}

@Preview
@Composable
private fun LoginScreenPreview() {
    MyMoviesTheme {
        LoginScreen(LoginState(error = LoginError.INVALID_CREDENTIALS)) { _, _ -> }
    }
}
