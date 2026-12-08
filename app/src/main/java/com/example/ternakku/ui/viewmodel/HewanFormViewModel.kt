package com.example.ternakku.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.repository.ApiResult
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HewanFormUiState(
    val nama: String = "",
    val jenis: String = "",
    val tanggalLahir: String = "",
    val harga: String = "",
    val status: String = "tersedia",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isSaved: Boolean = false
)

class HewanFormViewModel(private val repository: HewanRepository, private val editId: Int?) : ViewModel() {
    private val _uiState = MutableStateFlow(HewanFormUiState())
    val uiState: StateFlow<HewanFormUiState> = _uiState.asStateFlow()

    init {
        if (editId != null) loadForEdit(editId)
    }

    /** Menjalankan fungsi loadForEdit untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    private fun loadForEdit(id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            when (val result = repository.getById(id)) {
                is ApiResult.Success -> _uiState.value = result.data.toFormState()
                    .copy(isLoading = false)
                is ApiResult.Error -> _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = result.message)
                ApiResult.Loading -> Unit
            }
        }
    }

    private fun Hewan.toFormState() = HewanFormUiState(
        nama = nama,
        jenis = jenis,
        tanggalLahir = tanggalLahir,
        harga = harga.toString(),
        status = status
    )

    /** Menjalankan fungsi updateNama untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateNama(value: String) { _uiState.value = _uiState.value.copy(nama = value, errorMessage = null) }
    /** Menjalankan fungsi updateJenis untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateJenis(value: String) { _uiState.value = _uiState.value.copy(jenis = value, errorMessage = null) }
    /** Menjalankan fungsi updateTanggalLahir untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateTanggalLahir(value: String) { _uiState.value = _uiState.value.copy(tanggalLahir = value, errorMessage = null) }
    /** Menjalankan fungsi updateHarga untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateHarga(value: String) { _uiState.value = _uiState.value.copy(harga = value.filter(Char::isDigit), errorMessage = null) }
    /** Menjalankan fungsi updateStatus untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun updateStatus(value: String) { _uiState.value = _uiState.value.copy(status = value, errorMessage = null) }

    /** Menjalankan fungsi save untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    fun save() {
        val state = _uiState.value
        val harga = state.harga.toIntOrNull()
        if (state.nama.isBlank() || state.jenis.isBlank() || state.tanggalLahir.isBlank() || harga == null) {
            _uiState.value = state.copy(errorMessage = "Lengkapi data hewan dengan benar")
            return
        }
        val request = HewanRequest(state.nama.trim(), state.jenis.trim(), state.tanggalLahir.trim(), harga, state.status.trim())
        viewModelScope.launch {
            _uiState.value = state.copy(isLoading = true, errorMessage = null)
            val result = if (editId == null) repository.create(request) else repository.update(editId, request)
            _uiState.value = when (result) {
                is ApiResult.Success -> _uiState.value.copy(isLoading = false, isSaved = true)
                is ApiResult.Error -> _uiState.value.copy(isLoading = false, errorMessage = result.message)
                ApiResult.Loading -> _uiState.value
            }
        }
    }
}

class HewanFormViewModelFactory(private val repository: HewanRepository, private val editId: Int?) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = HewanFormViewModel(repository, editId) as T
}

