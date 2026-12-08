package com.example.ternakku.core.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R

/** Dialog reusable untuk meminta konfirmasi sebelum aksi penting dijalankan. */
@Composable
/** Menjalankan fungsi ConfirmDialog untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun ConfirmDialog(
    title: Int,
    message: Int,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(title)) },
        text = { Text(stringResource(message)) },
        confirmButton = { TextButton(onClick = onConfirm) { Text(stringResource(R.string.btn_confirm)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.btn_cancel)) } }
    )
}

