package com.example.ternakku.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.ternakku.R

@Composable
/** Menjalankan fungsi ternakkuColorScheme untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
private fun ternakkuColorScheme() = lightColorScheme(
    primary = colorResource(R.color.color_primary),
    onPrimary = colorResource(R.color.color_on_primary),
    primaryContainer = colorResource(R.color.color_primary_container),
    onPrimaryContainer = colorResource(R.color.color_on_primary_container),
    secondary = colorResource(R.color.color_secondary),
    tertiary = colorResource(R.color.color_tertiary),
    background = colorResource(R.color.color_background),
    surface = colorResource(R.color.color_surface),
    onBackground = colorResource(R.color.color_on_background),
    onSurface = colorResource(R.color.color_on_surface),
    outline = colorResource(R.color.color_outline),
    error = colorResource(R.color.color_error)
)

@Composable
/** Menjalankan fungsi TernakkuTheme untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun TernakkuTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ternakkuColorScheme(),
        typography = ternakkuTypography(),
        content = content
    )
}

