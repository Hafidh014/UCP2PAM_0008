package com.example.ternakku.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.ternakku.R

@Composable
/** Menjalankan fungsi ternakkuTypography untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun ternakkuTypography() = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = dimensionResource(R.dimen.text_size_body).value.sp,
        lineHeight = dimensionResource(R.dimen.text_size_body).value.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = dimensionResource(R.dimen.text_size_title).value.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = dimensionResource(R.dimen.text_size_heading).value.sp
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = dimensionResource(R.dimen.text_size_display).value.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = dimensionResource(R.dimen.text_size_label).value.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = dimensionResource(R.dimen.text_size_body_small).value.sp
    )
)

