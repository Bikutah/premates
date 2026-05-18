package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ar.com.premates.domain.model.Perfil

@Composable
fun HomeHeroCard(
    perfil: Perfil,
    modifier: Modifier = Modifier,
    onMasClick: () -> Unit = {}
) {
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val surfaceHigh      = MaterialTheme.colorScheme.surfaceContainerHigh
    val primary          = MaterialTheme.colorScheme.primary
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val rango            = perfil.rangoSolo
    val mainChamp        = perfil.campeones.firstOrNull()
    val rankTier         = runCatching { RankTier.valueOf(rango.tier) }
        .getOrDefault(RankTier.Esmeralda)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(MaterialTheme.shapes.medium)
            .drawBehind {
                drawRect(
                    brush = Brush.linearGradient(
                        colorStops = arrayOf(0f to primaryContainer, 0.7f to surfaceHigh),
                        start = Offset.Zero,
                        end   = Offset(size.width, size.height)
                    )
                )
            }
            .padding(20.dp)
    ) {
        Column {
            // ── Fila superior: avatar + nombre + botón más ──────────────
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Avatar con badge de nivel
                Box {
                    ChampAvatar(
                        initials = mainChamp?.inicialesAvatar ?: perfil.nombre.take(2).uppercase(),
                        color    = ChampColor.entries.getOrElse(mainChamp?.colorIndex ?: 0) { ChampColor.C0 },
                        size     = ChampSize.S64
                    )
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = 4.dp, y = 4.dp)
                            .size(22.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Text(
                            text       = "${perfil.nivel}",
                            fontSize   = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color      = primary
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text  = perfil.nombre,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = onPrimaryContainer
                    )
                    Text(
                        text  = "#${perfil.tag} · Nv ${perfil.nivel}",
                        style = MaterialTheme.typography.bodySmall,
                        color = onPrimaryContainer.copy(alpha = 0.8f)
                    )
                }

                PrematesIconButton(onClick = onMasClick) {
                    Icon(PrematesIcons.More, contentDescription = null, tint = onPrimaryContainer)
                }
            }

            Spacer(Modifier.height(20.dp))

            // ── Fila de rango ───────────────────────────────────────────
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                RankBadge(tier = rankTier, size = RankSize.S56)

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text  = "${rango.tier} ${rango.division}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = onPrimaryContainer
                    )
                    Text(
                        text  = "${rango.lp} LP · ${rango.victorias}G ${rango.derrotas}D",
                        style = MaterialTheme.typography.bodySmall,
                        color = onPrimaryContainer.copy(alpha = 0.85f)
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text  = "${rango.porcentajeVictorias}%",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = primary
                    )
                    Text(
                        text  = "VICTORIAS",
                        style = MaterialTheme.typography.labelSmall,
                        color = onPrimaryContainer.copy(alpha = 0.8f),
                        letterSpacing = 0.5.sp
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── Barra de LP ─────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.5f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(rango.lpProgress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(3.dp))
                        .background(primary)
                )
            }

            Spacer(Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text  = "${rango.lp} LP",
                    style = MaterialTheme.typography.labelSmall,
                    color = onPrimaryContainer.copy(alpha = 0.75f)
                )
                Text(
                    text  = "100 LP → ${rango.tier} I",
                    style = MaterialTheme.typography.labelSmall,
                    color = onPrimaryContainer.copy(alpha = 0.75f)
                )
            }
        }
    }
}
