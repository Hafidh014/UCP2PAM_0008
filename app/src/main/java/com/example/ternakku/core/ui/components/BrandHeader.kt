package com.example.ternakku.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.ternakku.R

/** Header branding berisi nama aplikasi, ikon ternak, dan tagline. */
@Composable
/** Menjalankan fungsi BrandHeader untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun BrandHeader(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    listOf(colorResource(R.color.color_primary), colorResource(R.color.color_secondary))
                ),
                shape = RoundedCornerShape(dimensionResource(R.dimen.dimen_radius_header))
            )
            .padding(dimensionResource(R.dimen.dimen_padding_large))
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Pets, contentDescription = null, tint = colorResource(R.color.color_on_primary))
            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.dimen_spacing_small)))
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineLarge,
                color = colorResource(R.color.color_on_primary),
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = stringResource(R.string.app_tagline),
            style = MaterialTheme.typography.bodyLarge,
            color = colorResource(R.color.color_on_primary)
        )
    }
}

