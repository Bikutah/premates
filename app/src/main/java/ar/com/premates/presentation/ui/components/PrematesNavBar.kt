package ar.com.premates.presentation.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

data class NavBarItem(
    val label: String,
    val icon: @Composable () -> Unit,
    val route: String
)

@Composable
fun PrematesNavBar(
    items: List<NavBarItem>,
    currentRoute: String,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        contentColor   = MaterialTheme.colorScheme.onSurface
    ) {
        items.forEach { item ->
            val selected = item.route == currentRoute
            NavigationBarItem(
                selected = selected,
                onClick  = { onItemClick(item.route) },
                icon     = item.icon,
                label    = { Text(item.label, style = MaterialTheme.typography.labelMedium) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor        = MaterialTheme.colorScheme.onSecondaryContainer,
                    selectedTextColor        = MaterialTheme.colorScheme.onSurface,
                    indicatorColor           = MaterialTheme.colorScheme.secondaryContainer,
                    unselectedIconColor      = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor      = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
