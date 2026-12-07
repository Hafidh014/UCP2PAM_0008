package com.example.ternakku.ui.screens.splash

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.di.ServiceLocator
import com.example.ternakku.ui.viewmodel.SplashViewModel
import com.example.ternakku.ui.viewmodel.SplashViewModelFactory

@Composable
fun SplashScreen(
    onDestination: (String) -> Unit,
    viewModel: SplashViewModel = viewModel(factory = SplashViewModelFactory(ServiceLocator.authRepository))
) {
    val state by viewModel.uiState.collectAsState()
    LaunchedEffect(state.destination) { state.destination?.let(onDestination) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(stringResource(R.string.app_name), color = colorResource(R.color.color_primary))
        CircularProgressIndicator()
    }
}
