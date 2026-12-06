package com.example.ternakku.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.VisualTransformation
import com.example.ternakku.R

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: Int,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    supportingText: Int? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.dimen_component_height)),
        label = { Text(stringResource(label)) },
        isError = isError,
        supportingText = supportingText?.let { { Text(stringResource(it)) } },
        visualTransformation = visualTransformation,
        singleLine = true
    )
}
