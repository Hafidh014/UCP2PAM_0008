package com.example.ternakku.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.SplashViewModel
import com.example.ternakku.ui.viewmodel.SplashViewModelFactory

@Composable
/** Menjalankan fungsi SplashScreen untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun SplashScreen(
    onDestination: (String) -> Unit,
    viewModel: SplashViewModel = viewModel(factory = SplashViewModelFactory(ServiceLocator.authRepository))
) {
    val state by viewModel.uiState.collectAsState()
    LaunchedEffect(state.destination) { state.destination?.let(onDestination) }
    Column(
        modifier = Modifier.fillMaxSize().background(colorResource(R.color.color_primary)).padding(dimensionResource(R.dimen.dimen_padding_large)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier.background(colorResource(R.color.color_primary_container), RoundedCornerShape(dimensionResource(R.dimen.dimen_radius_card))).padding(dimensionResource(R.dimen.dimen_padding_large)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(stringResource(R.string.app_name), color = colorResource(R.color.color_primary), style = androidx.compose.material3.MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_spacing_small)))
            Text(stringResource(R.string.app_tagline), color = colorResource(R.color.color_on_primary_container), style = androidx.compose.material3.MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.dimen_spacing_large)))
            CircularProgressIndicator(color = colorResource(R.color.color_primary))
        }
    }
}

