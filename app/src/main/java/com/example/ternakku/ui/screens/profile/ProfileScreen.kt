package com.example.ternakku.ui.screens.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R
import com.example.ternakku.core.ui.components.AppButton
import com.example.ternakku.core.ui.components.ConfirmDialog
import com.example.ternakku.di.ServiceLocator

@Composable
/** Menjalankan fungsi ProfileScreen untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun ProfileScreen(onLogout: () -> Unit, contentPadding: PaddingValues = PaddingValues()) {
    val showLogoutDialog = remember { mutableStateOf(false) }
    if (showLogoutDialog.value) {
        ConfirmDialog(R.string.logout_title, R.string.logout_message, onConfirm = {
            showLogoutDialog.value = false
            ServiceLocator.authRepository.logout()
            onLogout()
        }, onDismiss = { showLogoutDialog.value = false })
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(contentPadding).padding(dimensionResource(R.dimen.dimen_padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.dimen_spacing_medium))
    ) {
        Box(
            modifier = Modifier.size(dimensionResource(R.dimen.dimen_icon_large)).clip(CircleShape).background(colorResource(R.color.color_primary)),
            contentAlignment = Alignment.Center
        ) { Text(stringResource(R.string.app_name).take(1), color = colorResource(R.color.color_on_primary), style = androidx.compose.material3.MaterialTheme.typography.headlineMedium) }
        Text(stringResource(R.string.profile_title), style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
        Text(
            text = stringResource(R.string.section_profile_subtitle),
            style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
            color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant
        )
        androidx.compose.material3.Card {
            Column(modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_medium))) {
                Text(stringResource(R.string.profile_session_active), style = androidx.compose.material3.MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.app_tagline), style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
            }
        }
        AppButton(R.string.btn_logout, onClick = { showLogoutDialog.value = true })
    }
}

