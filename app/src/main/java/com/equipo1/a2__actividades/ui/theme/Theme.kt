package com.equipo1.a2__actividades.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary            = Blue20,
    onPrimary          = SurfaceLight,
    primaryContainer   = Blue90,
    onPrimaryContainer = Blue20,
    secondary          = BlueGrey40,
    onSecondary        = SurfaceLight,
    secondaryContainer = BlueGrey80,
    onSecondaryContainer = BlueGrey40,
    tertiary           = Cyan40,
    onTertiary         = SurfaceLight,
    tertiaryContainer  = Cyan80,
    background         = BackgroundLight,
    onBackground       = Color(0xFF1C1B1F),
    surface            = SurfaceLight,
    onSurface          = Color(0xFF1C1B1F),
)

private val DarkColorScheme = darkColorScheme(
    primary            = Blue80,
    onPrimary          = Blue20,
    primaryContainer   = Blue40,
    onPrimaryContainer = Blue90,
    secondary          = BlueGrey80,
    onSecondary        = BlueGrey40,
    tertiary           = Cyan80,
    onTertiary         = Cyan40,
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}
