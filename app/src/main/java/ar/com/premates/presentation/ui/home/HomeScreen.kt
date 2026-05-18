package ar.com.premates.presentation.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ar.com.premates.domain.model.Perfil
import ar.com.premates.presentation.ui.components.*
import ar.com.premates.presentation.viewmodel.home.HomeUiState
import ar.com.premates.presentation.viewmodel.home.HomeViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color    = MaterialTheme.colorScheme.surface
    ) {
        Column(Modifier.fillMaxSize()) {

            PrematesTopBar(
                title = {
                    Text("Premates", style = MaterialTheme.typography.titleLarge)
                },
                navigationIcon = {
                    PrematesIconButton(onClick = {}) {
                        Icon(PrematesIcons.Search, contentDescription = "Buscar")
                    }
                },
                actions = {
                    PrematesIconButton(onClick = {}) {
                        Icon(PrematesIcons.Notifications, contentDescription = "Notificaciones")
                    }
                }
            )

            Box(modifier = Modifier.weight(1f)) {
                when (val state = uiState) {
                    is HomeUiState.Loading -> PrematesLoaderScreen()
                    is HomeUiState.Success -> HomeContent(state.perfil)
                    is HomeUiState.Error   -> HomeError(
                        mensaje  = state.mensaje,
                        onRetry  = { viewModel.cargarPerfil() }
                    )
                }
            }

            PrematesNavBar(
                items = listOf(
                    NavBarItem("Inicio",  { Icon(PrematesIcons.Home,          null) }, "home"),
                    NavBarItem("En vivo", { Icon(PrematesIcons.Live,          null) }, "live"),
                    NavBarItem("Cerca",   { Icon(PrematesIcons.Nearby,        null) }, "nearby"),
                    NavBarItem("Meta",    { Icon(PrematesIcons.Meta,          null) }, "meta"),
                ),
                currentRoute  = "home",
                onItemClick   = {}
            )
        }
    }
}

@Composable
private fun HomeContent(perfil: Perfil) {
    var modoFiltro by remember { mutableStateOf("todas") }

    val partidasFiltradas = when (modoFiltro) {
        "clasif" -> perfil.partidas.filter { it.modo in listOf("Solo/Duo", "Flex") }
        "aram"   -> perfil.partidas.filter { it.modo == "ARAM" }
        else     -> perfil.partidas
    }

    LazyColumn(
        modifier       = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // Hero card
        item {
            HomeHeroCard(perfil = perfil)
        }

        // Sección mains
        item {
            SectionHeader(
                title  = "Mains",
                action = {
                    PrematesButton(
                        text    = "VER TODOS",
                        onClick = {},
                        variant = ButtonVariant.Text
                    )
                }
            )
        }

        item {
            LazyRow(
                contentPadding      = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(perfil.campeones) { campeon ->
                    ChampMainCard(campeon = campeon)
                }
            }
        }

        // Sección historial
        item {
            Spacer(Modifier.height(8.dp))
            SectionHeader(
                title  = "Historial",
                action = {
                    PrematesSegmentedButton(
                        items = listOf(
                            SegmentedItem("Todas",   "todas"),
                            SegmentedItem("Clasif.", "clasif"),
                            SegmentedItem("ARAM",    "aram"),
                        ),
                        selectedKey       = modoFiltro,
                        onSelectionChange = { modoFiltro = it }
                    )
                }
            )
        }

        items(partidasFiltradas) { partida ->
            MatchCard(partida = partida)
        }
    }
}

@Composable
private fun HomeError(mensaje: String, onRetry: () -> Unit) {
    Box(
        contentAlignment = androidx.compose.ui.Alignment.Center,
        modifier         = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Column(
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text  = mensaje,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            PrematesButton(
                text    = "Reintentar",
                onClick = onRetry,
                variant = ButtonVariant.Tonal
            )
        }
    }
}
