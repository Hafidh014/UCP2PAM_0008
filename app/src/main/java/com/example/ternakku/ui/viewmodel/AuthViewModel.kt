package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.repository.ApiResult
import com.example.ternakku.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false
)

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    /** Menjalankan fungsi updateEmail untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateEmail(value: String) { _uiState.value = _uiState.value.copy(email = value, errorMessage = null) }
    /** Menjalankan fungsi updatePassword untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updatePassword(value: String) { _uiState.value = _uiState.value.copy(password = value, errorMessage = null) }

    /** Menjalankan fungsi login untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun login() {
        val state = _uiState.value
        if (state.email.isBlank() || state.password.isBlank()) {
            _uiState.value = state.copy(errorMessage = "Email dan password wajib diisi")
            return
        }
        viewModelScope.launch {
            _uiState.value = state.copy(isLoading = true, errorMessage = null)
            when (val result = repository.login(state.email.trim(), state.password)) {
                is ApiResult.Success -> _uiState.value = _uiState.value.copy(isLoading = false, isLoggedIn = true)
                is ApiResult.Error -> _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = result.message)
                ApiResult.Loading -> Unit
            }
        }
    }

    /** Menjalankan fungsi logout untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun logout() {
        repository.logout()
        _uiState.value = AuthUiState()
    }
}

class AuthViewModelFactory(private val repository: AuthRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AuthViewModel(repository) as T
    }
}

