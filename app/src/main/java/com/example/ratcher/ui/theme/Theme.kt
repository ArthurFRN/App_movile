package com.example.ratcher.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = TealAccent,
    onPrimary = DarkNavyBg,
    primaryContainer = TealDark,
    onPrimaryContainer = Color.White,
    secondary = TealLight,
    onSecondary = DarkNavyBg,
    tertiary = AmarilloClaro,
    background = DarkNavyBg,
    onBackground = Color.White,
    surface = NavyCard,
    onSurface = Color.White,
    outline = Color(0xFF2C3E60)
)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealSoft,
    onPrimaryContainer = TealDark,
    secondary = TextoSecundario,
    secondaryContainer = TealLight,
    onSecondaryContainer = TealDark,
    tertiary = Amarillo,
    background = FondoPantalla,
    onBackground = TextoPrincipal,
    surface = SurfaceWhite,
    onSurface = TextoPrincipal,
    surfaceVariant = Color(0xFFEFF4F8),
    onSurfaceVariant = TextoSecundario,
    surfaceContainerHigh = Color.White,
    outline = BordeSuave,
    outlineVariant = Color(0xFFCBD5E1),
    error = Rojo
)

@Composable
fun RatcherTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

