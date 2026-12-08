package com.example.ternakku.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.VisualTransformation
import com.example.ternakku.R

/** Field input reusable untuk teks biasa, password, validasi, dan trailing content. */
@Composable
/** Menjalankan fungsi AppTextField untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: Int,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    supportingText: Int? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isPassword: Boolean = false,
    onPasswordVisibilityChange: (Boolean) -> Unit = {},
    trailingContent: (@Composable () -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.dimen_component_height)),
        minLines = 1,
        maxLines = 1,
        label = { Text(stringResource(label)) },
        isError = isError,
        supportingText = supportingText?.let { { Text(stringResource(it)) } },
        visualTransformation = visualTransformation,
        trailingIcon = trailingContent ?: if (isPassword) {
            {
                IconButton(onClick = { onPasswordVisibilityChange(visualTransformation != VisualTransformation.None) }) {
                    Icon(
                        imageVector = if (visualTransformation == VisualTransformation.None) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = stringResource(R.string.password_visibility)
                    )
                }
            }
        } else null,
        singleLine = true
    )
}

