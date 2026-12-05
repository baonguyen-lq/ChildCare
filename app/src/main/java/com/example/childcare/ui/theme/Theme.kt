package com.example.childcare.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.example.theme.ChCaPrimitiveColors
import com.example.theme.ChCaTheme

private val DarkColorScheme = darkColorScheme(
    primary = ChCaPrimitiveColors.PrimaryDark,
    secondary = ChCaPrimitiveColors.Terracotta,
    background = ChCaPrimitiveColors.BackgroundDark,
    surface = ChCaPrimitiveColors.SurfaceDark,
    onPrimary = ChCaPrimitiveColors.OnPrimaryDark,
    onBackground = ChCaPrimitiveColors.OnBackgroundDark,
    onSurface = ChCaPrimitiveColors.OnBackgroundDark,
)

private val LightColorScheme = lightColorScheme(
    primary = ChCaPrimitiveColors.PrimaryLight,
    secondary = ChCaPrimitiveColors.Terracotta,
    background = ChCaPrimitiveColors.BackgroundLight,
    surface = ChCaPrimitiveColors.SurfaceLight,
    onPrimary = ChCaPrimitiveColors.OnPrimaryLight,
    onBackground = ChCaPrimitiveColors.OnBackgroundLight,
    onSurface = ChCaPrimitiveColors.OnBackgroundLight,
)

@Composable
fun ChildCareTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    ChCaTheme(darkTheme = darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content,
        )
    }
}
