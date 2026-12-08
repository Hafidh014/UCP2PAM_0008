package com.example.ternakku.ui.screens.hewan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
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
/** Menjalankan fungsi HewanDetailScreen untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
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
                Row(
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.dimen_spacing_medium)),
                    horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_small))
                ) {
                    OutlinedButton(
                        onClick = onEdit,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = stringResource(R.string.hewan_edit_action)
                        )
                        Text(
                            text = stringResource(R.string.btn_edit),
                            modifier = Modifier.padding(start = dimensionResource(R.dimen.dimen_spacing_xs))
                        )
                    }
                    Button(
                        onClick = { showDeleteDialog.value = true },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error,
                            contentColor = MaterialTheme.colorScheme.onError
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = stringResource(R.string.hewan_delete_action)
                        )
                        Text(
                            text = stringResource(R.string.btn_delete),
                            modifier = Modifier.padding(start = dimensionResource(R.dimen.dimen_spacing_xs))
                        )
                    }
                }
            }
        }
    }
}

