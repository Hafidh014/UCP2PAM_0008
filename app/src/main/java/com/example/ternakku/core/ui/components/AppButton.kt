package com.example.ternakku.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R

/** Tombol standar aplikasi yang mendukung kondisi aktif, nonaktif, dan loading. */
@Composable
/** Menjalankan fungsi AppButton untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun AppButton(
    text: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    Button(
        onClick = onClick,
        enabled = enabled && !loading,
        modifier = modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.dimen_component_height)),
        shape = RoundedCornerShape(dimensionResource(R.dimen.dimen_radius_button))
    ) {
        if (loading) CircularProgressIndicator() else Text(stringResource(text))
    }
}

