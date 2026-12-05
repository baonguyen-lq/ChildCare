package com.example.childcare.ui.theme

import androidx.compose.material3.Typography
import com.example.theme.defaultChCaTypography

private val tokens = defaultChCaTypography

val Typography = Typography(
    headlineLarge = tokens.h1,
    headlineMedium = tokens.h2,
    headlineSmall = tokens.h3,
    bodyLarge = tokens.bodyMedium,
    bodyMedium = tokens.bodySmall,
    labelSmall = tokens.caption,
)
