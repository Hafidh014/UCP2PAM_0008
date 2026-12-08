package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.repository.ApiResult
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HewanDetailUiState(
    val isLoading: Boolean = true,
    val hewan: Hewan? = null,
    val errorMessage: String? = null,
    val isDeleted: Boolean = false,
    val isDeleting: Boolean = false
)

class HewanDetailViewModel(private val repository: HewanRepository, private val id: Int) : ViewModel() {
    private val _uiState = MutableStateFlow(HewanDetailUiState())
    val uiState: StateFlow<HewanDetailUiState> = _uiState.asStateFlow()

    init { loadDetail() }

    /** Menjalankan fungsi delete untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun delete() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isDeleting = true, errorMessage = null)
            when (val result = repository.delete(id)) {
                is ApiResult.Success -> _uiState.value = _uiState.value.copy(isDeleting = false, isDeleted = true)
                is ApiResult.Error -> _uiState.value = _uiState.value.copy(isDeleting = false, errorMessage = result.message)
                ApiResult.Loading -> Unit
            }
        }
    }

    /** Menjalankan fungsi loadDetail untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    private fun loadDetail() {
        viewModelScope.launch {
            when (val result = repository.getById(id)) {
                is ApiResult.Success -> _uiState.value = HewanDetailUiState(false, result.data)
                is ApiResult.Error -> _uiState.value = HewanDetailUiState(false, errorMessage = result.message)
                ApiResult.Loading -> Unit
            }
        }
    }
}

class HewanDetailViewModelFactory(private val repository: HewanRepository, private val id: Int) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = HewanDetailViewModel(repository, id) as T
}

