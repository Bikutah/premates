package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun PrematesTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    enabled: Boolean = true,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    trailingIcon: (@Composable () -> Unit)? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    supportingText: (@Composable () -> Unit)? = null
) {
    OutlinedTextField(
        value               = value,
        onValueChange       = onValueChange,
        label               = { Text(label) },
        modifier            = modifier,
        singleLine          = singleLine,
        enabled             = enabled,
        isError             = isError,
        visualTransformation = visualTransformation,
        keyboardOptions     = keyboardOptions,
        keyboardActions     = keyboardActions,
        trailingIcon        = trailingIcon,
        leadingIcon         = leadingIcon,
        supportingText      = supportingText,
        shape               = MaterialTheme.shapes.medium,
        textStyle           = MaterialTheme.typography.bodyLarge,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor      = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor    = MaterialTheme.colorScheme.outline,
            errorBorderColor        = MaterialTheme.colorScheme.error,
            focusedLabelColor       = MaterialTheme.colorScheme.primary,
            unfocusedLabelColor     = MaterialTheme.colorScheme.onSurfaceVariant,
            errorLabelColor         = MaterialTheme.colorScheme.error,
            focusedTextColor        = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor      = MaterialTheme.colorScheme.onSurface,
            disabledTextColor       = MaterialTheme.colorScheme.onSurfaceVariant,
            cursorColor             = MaterialTheme.colorScheme.primary,
            errorCursorColor        = MaterialTheme.colorScheme.error,
            focusedContainerColor   = MaterialTheme.colorScheme.surfaceContainerLowest,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            disabledContainerColor  = MaterialTheme.colorScheme.surfaceContainerLowest,
            errorContainerColor     = MaterialTheme.colorScheme.surfaceContainerLowest,
            focusedTrailingIconColor   = MaterialTheme.colorScheme.onSurfaceVariant,
            unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    )
}
