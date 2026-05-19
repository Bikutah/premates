package ar.com.premates.presentation.ui.live

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ar.com.premates.domain.model.EquipoEnVivo
import ar.com.premates.domain.model.JugadorEnVivo
import ar.com.premates.domain.model.PartidaEnVivo
import ar.com.premates.presentation.ui.components.*
import ar.com.premates.presentation.viewmodel.live.LiveUiState
import ar.com.premates.presentation.viewmodel.live.LiveViewModel

private val BlueColor = Color(0xFF4A8FD4)
private val RedColor  = Color(0xFFD44A4A)
private val WrGood    = Color(0xFF4FA870)
private val WrBad     = Color(0xFFD44A4A)

// ── Screen ─────────────────────────────────────────────────────────────────

@Composable
fun LiveScreen(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    onNavigateSettings: () -> Unit,
    viewModel: LiveViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PrematesScaffold(
        currentRoute       = currentRoute,
        onNavigate         = onNavigate,
        title              = "En vivo",
        onLogout           = onLogout,
        onNavigateSettings = onNavigateSettings
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when (val state = uiState) {
                is LiveUiState.Loading -> PrematesLoaderScreen()
                is LiveUiState.Success -> LiveContent(partida = state.partida)
            }
        }
    }
}

// ── Content ────────────────────────────────────────────────────────────────

@Composable
private fun LiveContent(partida: PartidaEnVivo) {
    LazyColumn(
        modifier       = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item { LiveBanner(partida = partida) }
        item { Spacer(Modifier.height(8.dp)) }
        item { ScoreCard(partida = partida) }
        item { Spacer(Modifier.height(8.dp)) }
        item { TeamBlock(equipo = partida.equipoAzul) }
        item { Spacer(Modifier.height(8.dp)) }
        item { TeamBlock(equipo = partida.equipoRojo) }
    }
}

// ── Live banner ────────────────────────────────────────────────────────────

@Composable
private fun LiveBanner(partida: PartidaEnVivo) {
    val transition = rememberInfiniteTransition(label = "live_pulse")
    val pulseAlpha by transition.animateFloat(
        initialValue  = 1f,
        targetValue   = 0.3f,
        animationSpec = infiniteRepeatable(
            animation  = tween(750, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Surface(
        modifier       = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color          = MaterialTheme.colorScheme.surfaceContainerLow,
        shape          = MaterialTheme.shapes.medium,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier          = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE53935).copy(alpha = pulseAlpha))
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text          = "EN VIVO · ${partida.timerDisplay}",
                    style         = MaterialTheme.typography.labelLarge,
                    color         = Color(0xFFE53935),
                    fontWeight    = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text  = "${partida.modo} · ${partida.mapa}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (partida.esRanked) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text          = "RANKED",
                        style         = MaterialTheme.typography.labelSmall,
                        color         = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontWeight    = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        modifier      = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

// ── Score card ─────────────────────────────────────────────────────────────

@Composable
private fun ScoreCard(partida: PartidaEnVivo) {
    PrematesCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        variant  = CardVariant.Elevated
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TeamScore(
                    label         = "EQUIPO AZUL",
                    kills         = partida.equipoAzul.kills.toString(),
                    promedioRango = partida.equipoAzul.promedioRango,
                    color         = BlueColor,
                    alignment     = Alignment.Start,
                    modifier      = Modifier.weight(1f)
                )
                Text(
                    text     = "vs",
                    style    = MaterialTheme.typography.titleMedium,
                    color    = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                TeamScore(
                    label         = "EQUIPO ROJO",
                    kills         = partida.equipoRojo.kills.toString(),
                    promedioRango = partida.equipoRojo.promedioRango,
                    color         = RedColor,
                    alignment     = Alignment.End,
                    modifier      = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(12.dp))
            GoldBar(
                oroAzul    = partida.oroAzul,
                oroRojo    = partida.oroRojo,
                ventajaOro = partida.ventajaOro
            )
        }
    }
}

@Composable
private fun TeamScore(
    label: String,
    kills: String,
    promedioRango: String,
    color: Color,
    alignment: Alignment.Horizontal,
    modifier: Modifier
) {
    Column(
        modifier            = modifier,
        horizontalAlignment = alignment
    ) {
        Text(
            text          = label,
            style         = MaterialTheme.typography.labelSmall,
            color         = color,
            fontWeight    = FontWeight.Bold,
            letterSpacing = 0.5.sp
        )
        Text(
            text       = kills,
            style      = MaterialTheme.typography.headlineSmall,
            color      = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )
        Text(
            text  = promedioRango,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun GoldBar(oroAzul: String, oroRojo: String, ventajaOro: String) {
    val blueVal = oroAzul.replace("k", "").toFloatOrNull() ?: 1f
    val redVal  = oroRojo.replace("k", "").toFloatOrNull() ?: 1f
    val total   = blueVal + redVal

    Column {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Text(
                text       = oroAzul,
                style      = MaterialTheme.typography.labelMedium,
                color      = BlueColor,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text  = ventajaOro,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text       = oroRojo,
                style      = MaterialTheme.typography.labelMedium,
                color      = RedColor,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        ) {
            Box(
                modifier = Modifier
                    .weight(blueVal / total)
                    .fillMaxHeight()
                    .background(BlueColor)
            )
            Box(
                modifier = Modifier
                    .weight(redVal / total)
                    .fillMaxHeight()
                    .background(RedColor)
            )
        }
    }
}

// ── Team block ─────────────────────────────────────────────────────────────

@Composable
private fun TeamBlock(equipo: EquipoEnVivo) {
    val teamColor = if (equipo.esAzul) BlueColor else RedColor
    val teamLabel = if (equipo.esAzul) "Equipo Azul" else "Equipo Rojo"

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text       = teamLabel,
            style      = MaterialTheme.typography.titleSmall,
            color      = teamColor,
            fontWeight = FontWeight.SemiBold,
            modifier   = Modifier.padding(bottom = 4.dp)
        )
        PrematesCard(
            modifier = Modifier.fillMaxWidth(),
            variant  = CardVariant.Outlined
        ) {
            equipo.jugadores.forEachIndexed { index, jugador ->
                PlayerRow(jugador = jugador)
                if (index < equipo.jugadores.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(start = 72.dp),
                        color    = MaterialTheme.colorScheme.outlineVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerRow(jugador: JugadorEnVivo) {
    val champColor = ChampColor.entries.getOrElse(jugador.colorIndex) { ChampColor.C0 }
    val rankTier   = RankTier.entries.getOrElse(jugador.tierIndex)    { RankTier.Plata }

    Row(
        modifier          = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ChampAvatar(
            initials = jugador.iniciales,
            color    = champColor,
            size     = ChampSize.S44
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text     = jugador.rol,
            style    = MaterialTheme.typography.labelSmall,
            color    = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(28.dp),
            maxLines = 1
        )
        Spacer(Modifier.width(4.dp))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text       = jugador.nombre,
                    style      = MaterialTheme.typography.bodyMedium,
                    color      = MaterialTheme.colorScheme.onSurface,
                    fontWeight = if (jugador.esVos) FontWeight.Bold else FontWeight.Normal,
                    maxLines   = 1,
                    overflow   = TextOverflow.Ellipsis
                )
                if (jugador.esVos) {
                    Spacer(Modifier.width(4.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text       = "VOS",
                            style      = MaterialTheme.typography.labelSmall,
                            color      = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold,
                            modifier   = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                RankBadge(tier = rankTier, size = RankSize.S16)
                Text(
                    text  = jugador.rangoLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        PlayerStat(value = jugador.kda, label = "KDA")
        Spacer(Modifier.width(8.dp))
        PlayerStat(
            value      = jugador.wr,
            label      = "WR",
            valueColor = when {
                jugador.wrDestacado > 0  -> WrGood
                jugador.wrDestacado < 0  -> WrBad
                else                     -> Color.Unspecified
            }
        )
    }
}

@Composable
private fun PlayerStat(
    value: String,
    label: String,
    valueColor: Color = Color.Unspecified
) {
    Column(horizontalAlignment = Alignment.End) {
        Text(
            text       = value,
            style      = MaterialTheme.typography.labelLarge,
            color      = if (valueColor == Color.Unspecified) MaterialTheme.colorScheme.onSurface else valueColor,
            fontWeight = FontWeight.Medium
        )
        Text(
            text  = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
