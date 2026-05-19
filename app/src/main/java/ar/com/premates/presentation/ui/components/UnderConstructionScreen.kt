package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun UnderConstructionScreen(
    title: String,
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    onNavigateSettings: () -> Unit
) {
    PrematesScaffold(
        currentRoute       = currentRoute,
        onNavigate         = onNavigate,
        title              = title,
        onLogout           = onLogout,
        onNavigateSettings = onNavigateSettings
    ) { padding ->
        Box(
            modifier         = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier            = Modifier.padding(horizontal = 40.dp)
            ) {
                Icon(
                    imageVector        = PrematesIcons.Build,
                    contentDescription = null,
                    modifier           = Modifier.size(64.dp),
                    tint               = MaterialTheme.colorScheme.primary
                )
                Text(
                    text      = "Estamos trabajando en ello",
                    style     = MaterialTheme.typography.titleLarge,
                    color     = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    text      = "Esta sección estará disponible próximamente.",
                    style     = MaterialTheme.typography.bodyMedium,
                    color     = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
