package ar.com.premates.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import ar.com.premates.presentation.navigation.PrematesRoute

@Composable
fun PrematesScaffold(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Premates",
    showBack: Boolean = false,
    onBack: () -> Unit = {},
    showNavBar: Boolean = true,
    onLogout: () -> Unit = {},
    onNavigateSettings: () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    var navigatingTo by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(currentRoute) { navigatingTo = null }

    Scaffold(
        modifier  = modifier,
        topBar    = {
            PrematesTopBar(
                title = { Text(title, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = if (showBack) {
                    {
                        PrematesIconButton(onClick = onBack) {
                            Icon(PrematesIcons.ArrowBack, contentDescription = "Volver")
                        }
                    }
                } else null,
                actions = {
                    PrematesIconButton(onClick = {}) {
                        Icon(PrematesIcons.Notifications, contentDescription = "Notificaciones")
                    }
                    ProfileMenu(
                        onNavigateSettings = onNavigateSettings,
                        onLogout           = onLogout
                    )
                }
            )
        },
        bottomBar = {
            if (showNavBar) {
                PrematesNavBar(
                    items = listOf(
                        NavBarItem("Inicio",  { Icon(PrematesIcons.Home,   null) }, PrematesRoute.Home.route),
                        NavBarItem("En vivo", { Icon(PrematesIcons.Live,   null) }, PrematesRoute.Live.route),
                        NavBarItem("Cerca",   { Icon(PrematesIcons.Nearby, null) }, PrematesRoute.Nearby.route),
                        NavBarItem("Meta",    { Icon(PrematesIcons.Meta,   null) }, PrematesRoute.Meta.route),
                    ),
                    currentRoute = currentRoute ?: "",
                    onItemClick  = { route ->
                        if (route != currentRoute) {
                            navigatingTo = route
                            onNavigate(route)
                        }
                    }
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { padding ->
        Box(Modifier.fillMaxSize()) {
            content(padding)

            AnimatedVisibility(
                visible = navigatingTo != null,
                enter   = fadeIn(tween(120)),
                exit    = fadeOut(tween(200))
            ) {
                Box(
                    modifier         = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

@Composable
private fun ProfileMenu(
    onNavigateSettings: () -> Unit,
    onLogout: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        PrematesIconButton(onClick = { expanded = true }) {
            ChampAvatar(initials = "MV", color = ChampColor.C4, size = ChampSize.S32)
        }

        DropdownMenu(
            expanded         = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text        = { Text("Configuración", style = MaterialTheme.typography.bodyMedium) },
                leadingIcon = { Icon(PrematesIcons.Tune, contentDescription = null) },
                onClick     = { expanded = false; onNavigateSettings() }
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            DropdownMenuItem(
                text        = { Text("Cerrar sesión", style = MaterialTheme.typography.bodyMedium) },
                leadingIcon = {
                    Icon(
                        PrematesIcons.Logout,
                        contentDescription = null,
                        tint               = MaterialTheme.colorScheme.error
                    )
                },
                onClick = { expanded = false; onLogout() }
            )
        }
    }
}
