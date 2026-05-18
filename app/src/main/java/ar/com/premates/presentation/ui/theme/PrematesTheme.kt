package ar.com.premates.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val colorScheme = darkColorScheme(
    primary          = Color(0xFFCDB8FF),
    onPrimary        = Color(0xFF2D1F5E),
    primaryContainer = Color(0xFF4A3880),
    onPrimaryContainer = Color(0xFFE6DEFF),
    surface          = Color(0xFF0f0f17),
    onSurface        = Color(0xFFE6DEFF),
    surfaceContainer = Color(0xFF1C1B2E),
    onSurfaceVariant = Color(0xFFC4BFCE),
    error            = Color(0xFFF2B8B5),
    onError          = Color(0xFF601410),
)

@Composable
fun PrematesTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}