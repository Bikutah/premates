package ar.com.premates.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val darkColorScheme = darkColorScheme(
    primary                 = Primary,
    onPrimary               = OnPrimary,
    primaryContainer        = PrimaryContainer,
    onPrimaryContainer      = OnPrimaryContainer,
    secondary               = Secondary,
    onSecondary             = OnSecondary,
    secondaryContainer      = SecondaryContainer,
    onSecondaryContainer    = OnSecondaryContainer,
    tertiary                = Tertiary,
    onTertiary              = OnTertiary,
    tertiaryContainer       = TertiaryContainer,
    onTertiaryContainer     = OnTertiaryContainer,
    error                   = Error,
    onError                 = OnError,
    errorContainer          = ErrorContainer,
    onErrorContainer        = OnErrorContainer,
    surface                 = Surface,
    onSurface               = OnSurface,
    surfaceContainerLowest  = SurfaceContainerLowest,
    surfaceContainerLow     = SurfaceContainerLow,
    surfaceContainer        = SurfaceContainer,
    surfaceContainerHigh    = SurfaceContainerHigh,
    surfaceContainerHighest = SurfaceContainerHighest,
    onSurfaceVariant        = OnSurfaceVariant,
    outline                 = Outline,
    outlineVariant          = OutlineVariant,
)

private val lightColorScheme = lightColorScheme(
    primary                 = PrimaryLight,
    onPrimary               = OnPrimaryLight,
    primaryContainer        = PrimaryContainerLight,
    onPrimaryContainer      = OnPrimaryContainerLight,
    secondary               = SecondaryLight,
    onSecondary             = OnSecondaryLight,
    secondaryContainer      = SecondaryContainerLight,
    onSecondaryContainer    = OnSecondaryContainerLight,
    tertiary                = TertiaryLight,
    onTertiary              = OnTertiaryLight,
    tertiaryContainer       = TertiaryContainerLight,
    onTertiaryContainer     = OnTertiaryContainerLight,
    error                   = ErrorLight,
    onError                 = OnErrorLight,
    errorContainer          = ErrorContainerLight,
    onErrorContainer        = OnErrorContainerLight,
    surface                 = SurfaceLight,
    onSurface               = OnSurfaceLight,
    surfaceContainerLowest  = SurfaceContainerLowestLight,
    surfaceContainerLow     = SurfaceContainerLowLight,
    surfaceContainer        = SurfaceContainerLt,
    surfaceContainerHigh    = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight,
    onSurfaceVariant        = OnSurfaceVariantLight,
    outline                 = OutlineLight,
    outlineVariant          = OutlineVariantLight,
)

@Composable
fun PrematesTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) darkColorScheme else lightColorScheme,
        typography  = PreMatesTypography,
        shapes      = PreMatesShapes,
        content     = content
    )
}
