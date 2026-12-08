package com.example.ternakku.ui.screens.hewan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import com.example.ternakku.core.ui.components.AppButton
import com.example.ternakku.core.ui.components.AppTextField
import com.example.ternakku.core.ui.components.ErrorBanner
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.HewanFormViewModel
import com.example.ternakku.ui.viewmodel.HewanFormViewModelFactory

@Composable
/** Menjalankan fungsi HewanFormScreen untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun HewanFormScreen(
    editId: Int?,
    onSaved: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(),
    viewModel: HewanFormViewModel = viewModel(factory = HewanFormViewModelFactory(ServiceLocator.hewanRepository, editId))
) {
    val state by viewModel.uiState.collectAsState()
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    if (state.isSaved) onSaved()
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        viewModel.updateTanggalLahir(SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(millis)))
                    }
                    showDatePicker = false
                }) { Text(stringResource(R.string.date_picker_confirm)) }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text(stringResource(R.string.date_picker_cancel)) }
            }
        ) { DatePicker(state = datePickerState) }
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(contentPadding).padding(dimensionResource(R.dimen.dimen_padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_medium))
    ) {
        Text(
            text = stringResource(if (editId == null) R.string.hewan_form_title_add else R.string.hewan_form_title_edit),
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = stringResource(if (editId == null) R.string.section_form_add_subtitle else R.string.section_form_edit_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        AppTextField(state.nama, viewModel::updateNama, R.string.hewan_name)
        AppTextField(state.jenis, viewModel::updateJenis, R.string.hewan_type)
        AppTextField(
            value = state.tanggalLahir,
            onValueChange = viewModel::updateTanggalLahir,
            label = R.string.hewan_birth_date,
            modifier = Modifier,
            trailingContent = {
                TextButton(onClick = { showDatePicker = true }) {
                    Text(stringResource(R.string.select_birth_date))
                }
            }
        )
        AppTextField(state.harga, viewModel::updateHarga, R.string.hewan_price)
        AppTextField(state.status, viewModel::updateStatus, R.string.hewan_status)
        state.errorMessage?.let { ErrorBanner(it) }
        AppButton(R.string.btn_save, viewModel::save, loading = state.isLoading)
    }
}

