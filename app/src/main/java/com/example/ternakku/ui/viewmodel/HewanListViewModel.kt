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

data class HewanListUiState(
    val isLoading: Boolean = false,
    val hewan: List<Hewan> = emptyList(),
    val query: String = "",
    val errorMessage: String? = null
) {
    val filteredHewan: List<Hewan>
        get() = if (query.isBlank()) hewan else hewan.filter {
            it.nama.contains(query, true) || it.jenis.contains(query, true) || it.status.contains(query, true)
        }
}

class HewanListViewModel(private val repository: HewanRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HewanListUiState())
    val uiState: StateFlow<HewanListUiState> = _uiState.asStateFlow()

    init { loadHewan() }

    /** Menjalankan fungsi loadHewan untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun loadHewan() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            when (val result = repository.getAll()) {
                is ApiResult.Success -> _uiState.value = _uiState.value.copy(isLoading = false, hewan = result.data)
                is ApiResult.Error -> _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = result.message)
                ApiResult.Loading -> Unit
            }
        }
    }

    /** Menjalankan fungsi updateQuery untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateQuery(query: String) { _uiState.value = _uiState.value.copy(query = query) }
}

class HewanListViewModelFactory(private val repository: HewanRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = HewanListViewModel(repository) as T
}

