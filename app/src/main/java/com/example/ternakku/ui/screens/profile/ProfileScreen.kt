package com.example.ternakku.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R
import com.example.ternakku.core.ui.components.AppButton
import com.example.ternakku.di.ServiceLocator

@Composable
fun ProfileScreen(onLogout: () -> Unit, contentPadding: PaddingValues = PaddingValues()) {
    Column(
        modifier = Modifier.fillMaxSize().padding(contentPadding).padding(dimensionResource(R.dimen.dimen_padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_medium))
    ) {
        Text(stringResource(R.string.profile_title))
        Text(stringResource(R.string.profile_session_active))
        AppButton(R.string.btn_logout, onClick = {
            ServiceLocator.authRepository.logout()
            onLogout()
        })
    }
}
