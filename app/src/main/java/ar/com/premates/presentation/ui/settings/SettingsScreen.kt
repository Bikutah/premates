package ar.com.premates.presentation.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ar.com.premates.presentation.ui.components.CardVariant
import ar.com.premates.presentation.ui.components.PrematesCard
import ar.com.premates.presentation.ui.components.PrematesScaffold
import ar.com.premates.presentation.ui.components.SectionHeader

@Composable
fun SettingsScreen(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
    onLogout: () -> Unit,
    darkTheme: Boolean,
    onToggleDarkTheme: () -> Unit
) {
    PrematesScaffold(
        currentRoute       = currentRoute,
        onNavigate         = onNavigate,
        title              = "Configuración",
        showBack           = true,
        onBack             = onBack,
        onLogout           = onLogout,
        onNavigateSettings = {}
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            SectionHeader(title = "Apariencia")

            PrematesCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                variant  = CardVariant.Outlined
            ) {
                Row(
                    modifier          = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            text  = "Modo oscuro",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text  = "Cambiar entre tema claro y oscuro",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked         = darkTheme,
                        onCheckedChange = { onToggleDarkTheme() },
                        colors          = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }
        }
    }
}
