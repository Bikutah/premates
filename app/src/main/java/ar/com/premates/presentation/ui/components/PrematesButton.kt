package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class ButtonVariant { Filled, Tonal, Elevated, Outlined, Text }

@Composable
fun PrematesButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Filled,
    enabled: Boolean = true,
    tall: Boolean = false,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val btnMod = modifier.height(if (tall) 56.dp else 40.dp)
    val content: @Composable RowScope.() -> Unit = {
        if (leadingIcon != null) {
            leadingIcon()
            Spacer(Modifier.width(8.dp))
        }
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
    when (variant) {
        ButtonVariant.Filled -> Button(
            onClick = onClick,
            modifier = btnMod,
            enabled = enabled,
            shape = MaterialTheme.shapes.extraLarge,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor   = MaterialTheme.colorScheme.onPrimary
            ),
            content = content
        )
        ButtonVariant.Tonal -> FilledTonalButton(
            onClick = onClick,
            modifier = btnMod,
            enabled = enabled,
            shape = MaterialTheme.shapes.extraLarge,
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor   = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            content = content
        )
        ButtonVariant.Elevated -> ElevatedButton(
            onClick = onClick,
            modifier = btnMod,
            enabled = enabled,
            shape = MaterialTheme.shapes.extraLarge,
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                contentColor   = MaterialTheme.colorScheme.primary
            ),
            content = content
        )
        ButtonVariant.Outlined -> OutlinedButton(
            onClick = onClick,
            modifier = btnMod,
            enabled = enabled,
            shape = MaterialTheme.shapes.extraLarge,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.primary
            ),
            content = content
        )
        ButtonVariant.Text -> TextButton(
            onClick = onClick,
            modifier = btnMod,
            enabled = enabled,
            shape = MaterialTheme.shapes.extraLarge,
            colors = ButtonDefaults.textButtonColors(
                contentColor = MaterialTheme.colorScheme.primary
            ),
            content = content
        )
    }
}
