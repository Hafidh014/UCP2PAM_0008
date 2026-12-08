package com.example.ternakku.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.core.ui.components.BrandHeader
import com.example.ternakku.core.ui.components.ErrorBanner
import com.example.ternakku.core.ui.components.KpiCard
import com.example.ternakku.core.ui.components.LoadingView
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.DashboardViewModel
import com.example.ternakku.ui.viewmodel.DashboardViewModelFactory

@Composable
        /** Menjalankan fungsi DashboardScreen untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun DashboardScreen(
    contentPadding: PaddingValues = PaddingValues(),
    viewModel: DashboardViewModel = viewModel(factory = DashboardViewModelFactory(ServiceLocator.hewanRepository))
) {
    val state by viewModel.uiState.collectAsState()
    when {
        state.isLoading -> LoadingView(Modifier.fillMaxSize())
        state.errorMessage != null -> ErrorBanner(
            state.errorMessage ?: stringResource(R.string.error_unknown)
        )

        else -> Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_medium))
        ) {
            BrandHeader()
            Column(
                modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_medium)),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_medium))
            ) {
                Text(
                    stringResource(R.string.dashboard_title),
                    style = androidx.compose.material3.MaterialTheme.typography.headlineMedium
                )
                Text(
                    stringResource(R.string.dashboard_subtitle),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
                )
                KpiCard(R.string.dashboard_total, state.totalHewan, Modifier.fillMaxWidth())
                if (state.totalHewan == 0) Text(stringResource(R.string.dashboard_empty_hint))
            }
        }
    }
}

