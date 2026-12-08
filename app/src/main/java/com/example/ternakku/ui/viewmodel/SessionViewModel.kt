package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ternakku.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SessionViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _unauthorized = MutableStateFlow(false)
    val unauthorized: StateFlow<Boolean> = _unauthorized.asStateFlow()

    /** Menjalankan fungsi checkSession untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun checkSession() { _unauthorized.value = !repository.hasSession() }
    /** Menjalankan fungsi clearUnauthorized untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun clearUnauthorized() { _unauthorized.value = false }
}

class SessionViewModelFactory(private val repository: AuthRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = SessionViewModel(repository) as T
}

