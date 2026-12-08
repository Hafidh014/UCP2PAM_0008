package com.example.ternakku.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R

/** Menampilkan indikator ketika aplikasi sedang mengambil atau memproses data. */
@Composable
/** Menjalankan fungsi LoadingView untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun LoadingView(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(dimensionResource(R.dimen.dimen_padding_large)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator()
        Text(stringResource(R.string.state_loading))
    }
}

/** Menampilkan informasi ketika daftar data masih kosong. */
@Composable
/** Menjalankan fungsi EmptyView untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun EmptyView(modifier: Modifier = Modifier, title: Int = R.string.empty_data_title, message: Int = R.string.empty_data_message) {
    Column(
        modifier = modifier.fillMaxWidth().padding(dimensionResource(R.dimen.dimen_padding_large)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(title), style = MaterialTheme.typography.titleMedium)
        Text(stringResource(message), style = MaterialTheme.typography.bodyMedium)
    }
}

/** Menampilkan pesan error umum pada halaman. */
@Composable
/** Menjalankan fungsi ErrorView untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun ErrorView(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(dimensionResource(R.dimen.dimen_padding_large)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) { Text(stringResource(R.string.state_error)) }
}

/** Menampilkan error spesifik dalam banner yang mudah terlihat pengguna. */
@Composable
/** Menjalankan fungsi ErrorBanner untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun ErrorBanner(message: String, modifier: Modifier = Modifier) {
    androidx.compose.material3.Surface(
        modifier = modifier.fillMaxWidth().padding(dimensionResource(R.dimen.dimen_padding_small)),
        color = androidx.compose.material3.MaterialTheme.colorScheme.errorContainer,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(dimensionResource(R.dimen.dimen_radius_field))
    ) {
        Text(
            text = message,
            color = androidx.compose.material3.MaterialTheme.colorScheme.onErrorContainer,
            modifier = Modifier.padding(dimensionResource(R.dimen.dimen_padding_small))
        )
    }
}

