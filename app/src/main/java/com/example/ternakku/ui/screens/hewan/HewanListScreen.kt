package com.example.ternakku.ui.screens.hewan

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Pets
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.core.ui.components.AppTextField
import com.example.ternakku.core.ui.components.EmptyView
import com.example.ternakku.core.ui.components.ErrorBanner
import com.example.ternakku.core.ui.components.LoadingView
import com.example.ternakku.core.ui.components.StatusBadge
import com.example.ternakku.core.ui.components.AppButton
import com.example.ternakku.core.util.formatRupiah
import com.example.ternakku.core.util.formatTanggal
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.HewanListViewModel
import com.example.ternakku.ui.viewmodel.HewanListViewModelFactory

@Composable
/** Menjalankan fungsi HewanListScreen untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun HewanListScreen(
    onHewanClick: (Int) -> Unit,
    onAdd: () -> Unit = {},
    contentPadding: PaddingValues = PaddingValues(),
    viewModel: HewanListViewModel = viewModel(factory = HewanListViewModelFactory(ServiceLocator.hewanRepository))
) {
    val state by viewModel.uiState.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) {
                Icon(Icons.Default.Pets, contentDescription = stringResource(R.string.add_content))
            }
        }
    ) { scaffoldPadding ->
    Column(modifier = Modifier.fillMaxSize().padding(contentPadding).padding(scaffoldPadding)) {
        Text(
            text = stringResource(R.string.hewan_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(top = dimensionResource(R.dimen.dimen_padding_medium), start = dimensionResource(R.dimen.dimen_padding_medium), end = dimensionResource(R.dimen.dimen_padding_medium))
        )
        Text(
            text = stringResource(R.string.section_hewan_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.dimen_padding_medium))
        )
        AppTextField(
            value = state.query,
            onValueChange = viewModel::updateQuery,
            label = R.string.hewan_search_hint,
            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.dimen_padding_medium)),
            trailingContent = if (state.query.isNotBlank()) {
                { IconButton(onClick = { viewModel.updateQuery("") }) { Icon(Icons.Default.Clear, stringResource(R.string.search_clear)) } }
            } else null
        )
        when {
            state.isLoading -> LoadingView()
            state.errorMessage != null -> ErrorBanner(state.errorMessage ?: stringResource(R.string.error_unknown))
            state.filteredHewan.isEmpty() -> if (state.query.isBlank()) {
                EmptyView()
            } else {
                EmptyView(title = R.string.empty_search_title, message = R.string.empty_search_message)
            }
            else -> LazyColumn(
                contentPadding = PaddingValues(
                    start = dimensionResource(R.dimen.dimen_padding_medium),
                    top = dimensionResource(R.dimen.dimen_padding_medium),
                    end = dimensionResource(R.dimen.dimen_padding_medium),
                    bottom = dimensionResource(R.dimen.dimen_spacing_xl)
                ),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_small))
            ) {
                items(state.filteredHewan, key = { it.id }) { hewan ->
                    Card(modifier = Modifier.fillMaxWidth().clickable { onHewanClick(hewan.id) }) {
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_medium)),
                            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_small))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Pets,
                                contentDescription = stringResource(R.string.hewan_type_icon),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column {
                            Text(hewan.nama, style = MaterialTheme.typography.titleLarge)
                            Text(hewan.jenis)
                            Text(stringResource(R.string.hewan_birth_format, formatTanggal(hewan.tanggalLahir)))
                            Text(stringResource(R.string.hewan_price_format, formatRupiah(hewan.harga)))
                            StatusBadge(hewan.status)
                            }
                        }
                    }
                }
            }
        }
    }
    }
}

