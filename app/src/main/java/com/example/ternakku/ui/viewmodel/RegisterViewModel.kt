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

data class RegisterUiState(val username: String = "", val email: String = "", val password: String = "", val isLoading: Boolean = false, val errorMessage: String? = null, val isRegistered: Boolean = false)

class RegisterViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()
    /** Menjalankan fungsi updateUsername untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateUsername(v: String) { _uiState.value = _uiState.value.copy(username = v, errorMessage = null) }
    /** Menjalankan fungsi updateEmail untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateEmail(v: String) { _uiState.value = _uiState.value.copy(email = v, errorMessage = null) }
    /** Menjalankan fungsi updatePassword untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updatePassword(v: String) { _uiState.value = _uiState.value.copy(password = v, errorMessage = null) }
    /** Menjalankan fungsi register untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun register() {
        val s = _uiState.value
        if (s.username.isBlank() || s.email.isBlank() || s.password.isBlank()) { _uiState.value = s.copy(errorMessage = "Semua field wajib diisi"); return }
        viewModelScope.launch {
            _uiState.value = s.copy(isLoading = true, errorMessage = null)
            _uiState.value = when (val result = repository.register(s.username.trim(), s.email.trim(), s.password)) {
                is ApiResult.Success -> _uiState.value.copy(isLoading = false, isRegistered = true)
                is ApiResult.Error -> _uiState.value.copy(isLoading = false, errorMessage = result.message)
                ApiResult.Loading -> _uiState.value
            }
        }
    }
}

class RegisterViewModelFactory(private val repository: AuthRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST") override fun <T : ViewModel> create(modelClass: Class<T>): T = RegisterViewModel(repository) as T
}

