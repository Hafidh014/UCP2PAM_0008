package com.example.ternakku.core.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R

/** Card ringkasan untuk menampilkan label KPI dan nilai statistik. */
@Composable
/** Menjalankan fungsi KpiCard untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun KpiCard(label: Int, value: Int, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row(modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_medium))) {
            Icon(
                imageVector = Icons.Default.Pets,
                contentDescription = null,
                tint = colorResource(R.color.color_primary)
            )
            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.dimen_spacing_small)))
            Column {
                Text(stringResource(label), style = MaterialTheme.typography.labelMedium)
                Text(value.toString(), style = MaterialTheme.typography.displaySmall)
            }
        }
    }
}

