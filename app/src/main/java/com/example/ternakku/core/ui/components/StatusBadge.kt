package com.example.ternakku.core.ui.components

import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.ternakku.R

/** Badge status hewan dengan warna yang menyesuaikan kondisi ternak. */
@Composable
/** Menjalankan fungsi StatusBadge untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun StatusBadge(status: String) {
    val color = when (status.lowercase()) {
        "sakit" -> colorResource(R.color.color_status_sick)
        "perlu perhatian" -> colorResource(R.color.color_status_attention)
        else -> colorResource(R.color.color_status_healthy)
    }
    AssistChip(
        onClick = {},
        label = { Text(status) },
        colors = AssistChipDefaults.assistChipColors(labelColor = color)
    )
}

