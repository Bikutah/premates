package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class CardVariant { Filled, Elevated, Outlined }

@Composable
fun PrematesCard(
    modifier: Modifier = Modifier,
    variant: CardVariant = CardVariant.Filled,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    when (variant) {
        CardVariant.Filled -> if (onClick != null) {
            Card(
                onClick = onClick,
                modifier = modifier,
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                ),
                content = content
            )
        } else {
            Card(
                modifier = modifier,
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                ),
                content = content
            )
        }

        CardVariant.Elevated -> if (onClick != null) {
            ElevatedCard(
                onClick = onClick,
                modifier = modifier,
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ),
                content = content
            )
        } else {
            ElevatedCard(
                modifier = modifier,
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ),
                content = content
            )
        }

        CardVariant.Outlined -> if (onClick != null) {
            OutlinedCard(
                onClick = onClick,
                modifier = modifier,
                shape = MaterialTheme.shapes.extraSmall,
                colors = CardDefaults.outlinedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                content = content
            )
        } else {
            OutlinedCard(
                modifier = modifier,
                shape = MaterialTheme.shapes.extraSmall,
                colors = CardDefaults.outlinedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                content = content
            )
        }
    }
}
