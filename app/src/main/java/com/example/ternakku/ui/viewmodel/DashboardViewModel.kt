package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.repository.ApiResult
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DashboardUiState(val isLoading: Boolean = true, val totalHewan: Int = 0, val errorMessage: String? = null)

class DashboardViewModel(private val repository: HewanRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init { load() }

    /** Menjalankan fungsi load untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    private fun load() {
        viewModelScope.launch {
            when (val result = repository.getAll()) {
                is ApiResult.Success -> _uiState.value = DashboardUiState(false, result.data.size)
                is ApiResult.Error -> _uiState.value = DashboardUiState(false, errorMessage = result.message)
                ApiResult.Loading -> Unit
            }
        }
    }
}

class DashboardViewModelFactory(private val repository: HewanRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = DashboardViewModel(repository) as T
}

