package ar.com.premates.presentation.ui.cerca

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ar.com.premates.domain.model.JugadorCerca
import ar.com.premates.domain.model.JugadoresCerca
import ar.com.premates.presentation.ui.components.*
import ar.com.premates.presentation.viewmodel.cerca.CercaUiState
import ar.com.premates.presentation.viewmodel.cerca.CercaViewModel

private val OnlineColor = Color(0xFF4FA870)

// ── Screen ─────────────────────────────────────────────────────────────────

@Composable
fun CercaScreen(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit,
    onNavigateSettings: () -> Unit,
    viewModel: CercaViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PrematesScaffold(
        currentRoute       = currentRoute,
        onNavigate         = onNavigate,
        title              = "Cerca",
        onLogout           = onLogout,
        onNavigateSettings = onNavigateSettings
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when (val state = uiState) {
                is CercaUiState.Loading -> PrematesLoaderScreen()
                is CercaUiState.Success -> CercaContent(datos = state.datos)
            }
        }
    }
}

// ── Content ────────────────────────────────────────────────────────────────

@Composable
private fun CercaContent(datos: JugadoresCerca) {
    var filtros by remember {
        mutableStateOf(setOf("Tu rango"))
    }

    LazyColumn(
        modifier       = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item { MapInfoCard(datos = datos) }

        item {
            FilterChipsRow(
                filtrosSeleccionados = filtros,
                onToggle             = { chip ->
                    filtros = if (filtros.contains(chip)) filtros - chip else filtros + chip
                }
            )
        }

        item {
            SectionHeader(
                title    = "Jugadores cerca",
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        items(datos.jugadores) { jugador ->
            NearbyPlayerRow(jugador = jugador)
            HorizontalDivider(
                modifier = Modifier.padding(start = 80.dp),
                color    = MaterialTheme.colorScheme.outlineVariant
            )
        }
    }
}

// ── Map info card ──────────────────────────────────────────────────────────

@Composable
private fun MapInfoCard(datos: JugadoresCerca) {
    val transition = rememberInfiniteTransition(label = "map_pulse")

    // 4 dots con distintos delays
    val pulses = (0..3).map { i ->
        transition.animateFloat(
            initialValue  = 0f,
            targetValue   = 1f,
            animationSpec = infiniteRepeatable(
                animation   = tween(2000, easing = LinearEasing),
                repeatMode  = RepeatMode.Restart,
                initialStartOffset = StartOffset(i * 500)
            ),
            label = "pulse_$i"
        )
    }

    val primary   = MaterialTheme.colorScheme.primary
    val tertiary  = MaterialTheme.colorScheme.tertiary
    val outline   = MaterialTheme.colorScheme.outlineVariant
    val surfaceLow = MaterialTheme.colorScheme.surfaceContainerLow

    Surface(
        modifier       = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color          = MaterialTheme.colorScheme.surfaceContainerLow,
        shape          = MaterialTheme.shapes.medium,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier          = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Mapa con dots animados
            Box(
                modifier = Modifier
                    .width(90.dp)
                    .height(200.dp)
                    .drawBehind {
                        val w = size.width
                        val h = size.height

                        // Silueta simplificada de Argentina
                        val shape = Path().apply {
                            moveTo(w * .50f, h * .03f)
                            cubicTo(w * .70f, h * .08f, w * .80f, h * .18f, w * .78f, h * .30f)
                            cubicTo(w * .82f, h * .42f, w * .75f, h * .55f, w * .72f, h * .65f)
                            cubicTo(w * .68f, h * .75f, w * .60f, h * .85f, w * .55f, h * .93f)
                            cubicTo(w * .48f, h * .98f, w * .38f, h * .97f, w * .32f, h * .92f)
                            cubicTo(w * .25f, h * .84f, w * .22f, h * .72f, w * .24f, h * .60f)
                            cubicTo(w * .20f, h * .48f, w * .22f, h * .36f, w * .26f, h * .26f)
                            cubicTo(w * .28f, h * .16f, w * .36f, h * .06f, w * .50f, h * .03f)
                            close()
                        }
                        drawPath(shape, color = outline.copy(alpha = 0.4f))
                        drawPath(shape, color = primary.copy(alpha = 0.08f))
                        drawPath(shape, color = outline.copy(alpha = 0.6f), style = Stroke(width = 1.2.dp.toPx()))

                        // Dots fijos (jugadores lejanos)
                        drawCircle(primary, radius = 3.5.dp.toPx(), center = Offset(w * .42f, h * .34f))
                        drawCircle(surfaceLow, radius = 2.dp.toPx(), center = Offset(w * .42f, h * .34f))
                        drawCircle(tertiary, radius = 3.5.dp.toPx(), center = Offset(w * .38f, h * .58f))
                        drawCircle(surfaceLow, radius = 2.dp.toPx(), center = Offset(w * .38f, h * .58f))

                        // Dots animados (jugadores cerca)
                        val dotPositions = listOf(
                            Offset(w * .46f, h * .52f) to primary,
                            Offset(w * .40f, h * .46f) to tertiary,
                            Offset(w * .50f, h * .43f) to primary,
                            Offset(w * .44f, h * .57f) to tertiary,
                        )
                        dotPositions.forEachIndexed { i, (pos, color) ->
                            val p = pulses[i].value
                            drawCircle(
                                color  = color.copy(alpha = (1f - p) * 0.4f),
                                radius = (6 + p * 12).dp.toPx(),
                                center = pos
                            )
                            drawCircle(color = color, radius = 3.5.dp.toPx(), center = pos)
                            drawCircle(color = surfaceLow, radius = 2.dp.toPx(), center = pos)
                        }
                    }
            )

            Spacer(Modifier.width(16.dp))

            // Info
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text          = "UBICACIÓN",
                    style         = MaterialTheme.typography.labelSmall,
                    color         = MaterialTheme.colorScheme.onSurfaceVariant,
                    letterSpacing = 1.sp
                )
                Text(
                    text       = datos.pais,
                    style      = MaterialTheme.typography.titleMedium,
                    color      = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text  = "${datos.ciudad} · ${datos.servidor}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(8.dp))

                StatRow(
                    value = "${datos.totalCerca}",
                    label = "jugadores cerca"
                )
                StatRow(
                    value     = "${datos.enLineaAhora}",
                    label     = "en línea ahora",
                    valueColor = OnlineColor
                )
            }
        }
    }
}

@Composable
private fun StatRow(
    value: String,
    label: String,
    valueColor: Color = Color.Unspecified
) {
    Row(
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(
                    if (valueColor != Color.Unspecified) valueColor
                    else MaterialTheme.colorScheme.primary
                )
        )
        Text(
            text  = buildString {
                append(value)
                append(" ")
                append(label)
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ── Filter chips ───────────────────────────────────────────────────────────

private val FILTROS = listOf("Tu rango", "Mismo rol", "En línea", "< 50 km")

@Composable
private fun FilterChipsRow(
    filtrosSeleccionados: Set<String>,
    onToggle: (String) -> Unit
) {
    LazyRow(
        contentPadding        = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(FILTROS) { filtro ->
            PrematesFilterChip(
                label            = filtro,
                selected         = filtrosSeleccionados.contains(filtro),
                onSelectedChange = { onToggle(filtro) }
            )
        }
    }
}

// ── Player row ─────────────────────────────────────────────────────────────

@Composable
private fun NearbyPlayerRow(jugador: JugadorCerca) {
    val champColor = ChampColor.entries.getOrElse(jugador.colorIndex) { ChampColor.C0 }
    val rankTier   = RankTier.entries.getOrElse(jugador.tierIndex)    { RankTier.Plata }
    val distancia  = if (jugador.distanciaKm < 10f)
        "${"%.1f".format(jugador.distanciaKm)} km"
    else
        "${jugador.distanciaKm.toInt()} km"

    Row(
        modifier          = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar con indicador online
        Box {
            ChampAvatar(
                initials = jugador.iniciales,
                color    = champColor,
                size     = ChampSize.S48
            )
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .align(Alignment.BottomEnd)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(if (jugador.enLinea) OnlineColor else MaterialTheme.colorScheme.outlineVariant)
                        .align(Alignment.Center)
                )
            }
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text(
                text      = jugador.nombre,
                style     = MaterialTheme.typography.bodyMedium,
                color     = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Medium,
                maxLines  = 1,
                overflow  = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                RankBadge(tier = rankTier, size = RankSize.S16)
                Text(
                    text  = "${jugador.rangoLabel} · ${jugador.ciudad} · $distancia",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        PrematesButton(
            text    = "Invitar",
            onClick = {},
            variant = ButtonVariant.Tonal
        )
    }
}
