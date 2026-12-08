package com.example.ternakku.ui.screens.hewan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.ternakku.core.ui.components.ConfirmDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.core.ui.components.EmptyView
import com.example.ternakku.core.ui.components.ErrorBanner
import com.example.ternakku.core.ui.components.LoadingView
import com.example.ternakku.core.ui.components.StatusBadge
import com.example.ternakku.core.util.formatRupiah
import com.example.ternakku.core.util.formatTanggal
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.HewanDetailViewModel
import com.example.ternakku.ui.viewmodel.HewanDetailViewModelFactory

@Composable
fun HewanDetailScreen(
    id: Int,
    onEdit: () -> Unit,
    onDeleted: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(),
    viewModel: HewanDetailViewModel = viewModel(factory = HewanDetailViewModelFactory(ServiceLocator.hewanRepository, id))
) {
    val state by viewModel.uiState.collectAsState()
    val showDeleteDialog = remember { mutableStateOf(false) }
    LaunchedEffect(state.isDeleted) { if (state.isDeleted) onDeleted() }
    if (showDeleteDialog.value) {
        ConfirmDialog(R.string.delete_title, R.string.delete_message, viewModel::delete) { showDeleteDialog.value = false }
    }
    when {
        state.isLoading -> LoadingView(Modifier.fillMaxSize())
        state.errorMessage != null -> ErrorBanner(state.errorMessage ?: stringResource(R.string.error_unknown))
        state.hewan == null -> EmptyView()
        else -> {
            val hewan = state.hewan ?: return
            Column(
                modifier = Modifier.fillMaxSize().padding(contentPadding).padding(dimensionResource(R.dimen.dimen_padding_medium))
            ) {
                Icon(Icons.Default.Pets, contentDescription = stringResource(R.string.hewan_detail_icon), tint = MaterialTheme.colorScheme.primary)
                Text(hewan.nama, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = stringResource(R.string.section_detail_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(hewan.jenis)
                Text(stringResource(R.string.hewan_birth_format, formatTanggal(hewan.tanggalLahir)))
                Text(stringResource(R.string.hewan_price_format, formatRupiah(hewan.harga)))
                StatusBadge(hewan.status)
                TextButton(onClick = onEdit) {
                    Text(stringResource(R.string.btn_edit))
                }
                TextButton(onClick = { showDeleteDialog.value = true }) {
                    Text(stringResource(R.string.btn_delete))
                }
            }
        }
    }
}
