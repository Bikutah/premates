package ar.com.premates.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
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
    topBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    var navigatingTo by remember { mutableStateOf<String?>(null) }

    // Cuando la ruta cambia, el nuevo screen ya cargó → sacamos el loader
    LaunchedEffect(currentRoute) {
        navigatingTo = null
    }

    Scaffold(
        modifier       = modifier,
        topBar         = topBar,
        bottomBar      = {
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
