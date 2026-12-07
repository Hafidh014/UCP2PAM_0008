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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.example.ternakku.core.util.formatRupiah
import com.example.ternakku.core.util.formatTanggal
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.HewanListViewModel
import com.example.ternakku.ui.viewmodel.HewanListViewModelFactory

@Composable
fun HewanListScreen(
    onHewanClick: (Int) -> Unit,
    contentPadding: PaddingValues = PaddingValues(),
    viewModel: HewanListViewModel = viewModel(factory = HewanListViewModelFactory(ServiceLocator.hewanRepository))
) {
    val state by viewModel.uiState.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(contentPadding)) {
        Text(
            text = stringResource(R.string.hewan_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_medium))
        )
        AppTextField(
            value = state.query,
            onValueChange = viewModel::updateQuery,
            label = R.string.hewan_search_hint,
            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.dimen_padding_medium))
        )
        when {
            state.isLoading -> LoadingView()
            state.errorMessage != null -> ErrorBanner(state.errorMessage ?: "")
            state.filteredHewan.isEmpty() -> EmptyView()
            else -> LazyColumn(
                contentPadding = PaddingValues(dimensionResource(R.dimen.dimen_padding_medium)),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_small))
            ) {
                items(state.filteredHewan, key = { it.id }) { hewan ->
                    Card(modifier = Modifier.fillMaxWidth().clickable { onHewanClick(hewan.id) }) {
                        Column(modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_medium))) {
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
