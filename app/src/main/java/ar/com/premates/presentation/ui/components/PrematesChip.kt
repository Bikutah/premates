package ar.com.premates.presentation.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrematesFilterChip(
    label: String,
    selected: Boolean,
    onSelectedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    FilterChip(
        selected = selected,
        onClick  = { onSelectedChange(!selected) },
        label    = { Text(label, style = MaterialTheme.typography.labelLarge) },
        modifier = modifier,
        enabled  = enabled,
        leadingIcon = if (selected) leadingIcon else null,
        shape = MaterialTheme.shapes.small,
        colors = FilterChipDefaults.filterChipColors(
            containerColor         = MaterialTheme.colorScheme.surface,
            labelColor             = MaterialTheme.colorScheme.onSurfaceVariant,
            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            selectedLabelColor     = MaterialTheme.colorScheme.onSecondaryContainer,
            selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer
        ),
        border = FilterChipDefaults.filterChipBorder(
            enabled  = enabled,
            selected = selected,
            borderColor = MaterialTheme.colorScheme.outline,
            selectedBorderColor = MaterialTheme.colorScheme.secondaryContainer,
            borderWidth = 1.dp,
            selectedBorderWidth = 0.dp
        )
    )
}

data class SegmentedItem(val label: String, val key: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrematesSegmentedButton(
    items: List<SegmentedItem>,
    selectedKey: String,
    onSelectionChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    SingleChoiceSegmentedButtonRow(modifier = modifier) {
        items.forEachIndexed { index, item ->
            SegmentedButton(
                selected = item.key == selectedKey,
                onClick  = { onSelectionChange(item.key) },
                shape    = SegmentedButtonDefaults.itemShape(index = index, count = items.size),
                colors   = SegmentedButtonDefaults.colors(
                    activeContainerColor   = MaterialTheme.colorScheme.secondaryContainer,
                    activeContentColor     = MaterialTheme.colorScheme.onSecondaryContainer,
                    inactiveContainerColor = MaterialTheme.colorScheme.surface,
                    inactiveContentColor   = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(item.label, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
