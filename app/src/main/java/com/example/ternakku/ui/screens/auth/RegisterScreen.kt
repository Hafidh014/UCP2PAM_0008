package com.example.ternakku.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.core.ui.components.AppButton
import com.example.ternakku.core.ui.components.AppTextField
import com.example.ternakku.core.ui.components.ErrorBanner
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.RegisterViewModel
import com.example.ternakku.ui.viewmodel.RegisterViewModelFactory

@Composable
fun RegisterScreen(onRegistered: () -> Unit, contentPadding: PaddingValues = PaddingValues(), viewModel: RegisterViewModel = viewModel(factory = RegisterViewModelFactory(ServiceLocator.authRepository))) {
    val state by viewModel.uiState.collectAsState()
    var passwordVisible by remember { mutableStateOf(false) }
    if (state.isRegistered) onRegistered()
    Column(Modifier.fillMaxSize().padding(contentPadding).padding(dimensionResource(R.dimen.dimen_padding_medium)), verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_medium))) {
        Text(stringResource(R.string.register_title), style = MaterialTheme.typography.headlineMedium)
        AppTextField(state.username, viewModel::updateUsername, R.string.register_username)
        AppTextField(state.email, viewModel::updateEmail, R.string.login_email)
        AppTextField(
            value = state.password,
            onValueChange = viewModel::updatePassword,
            label = R.string.login_password,
            visualTransformation = if (passwordVisible) androidx.compose.ui.text.input.VisualTransformation.None else PasswordVisualTransformation(),
            isPassword = true,
            onPasswordVisibilityChange = { passwordVisible = !passwordVisible }
        )
        state.errorMessage?.let { ErrorBanner(it) }
        AppButton(R.string.btn_register, viewModel::register, loading = state.isLoading)
    }
}
