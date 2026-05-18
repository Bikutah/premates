package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class RankTier {
    Hierro, Bronce, Plata, Oro, Platino, Esmeralda, Diamante, Maestro, GM, Retador
}

enum class RankSize(val dp: Dp) {
    S16(16.dp), S32(32.dp), S48(48.dp), S56(56.dp)
}

@Composable
fun RankBadge(
    tier: RankTier,
    size: RankSize = RankSize.S48,
    modifier: Modifier = Modifier
) {
    val (start, end) = rankGradients[tier.ordinal]
    Box(
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .drawBehind {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(start, end),
                        start  = Offset.Zero,
                        end    = Offset(this.size.width, this.size.height)
                    )
                )
            }
    )
}

private val rankGradients: List<Pair<Color, Color>> = listOf(
    Color(0xFF6b6b6b) to Color(0xFF3d3d3d), // Hierro
    Color(0xFFa77056) to Color(0xFF5a3a2a), // Bronce
    Color(0xFF9aa5b1) to Color(0xFF5c6670), // Plata
    Color(0xFFe0b34a) to Color(0xFF8a6620), // Oro
    Color(0xFF6dc7b8) to Color(0xFF2d6b5f), // Platino
    Color(0xFF4fa870) to Color(0xFF1e5a36), // Esmeralda
    Color(0xFF8fb4e8) to Color(0xFF3a5c94), // Diamante
    Color(0xFFc77ddf) to Color(0xFF6a2e88), // Maestro
    Color(0xFFe85454) to Color(0xFF7a1d1d), // GM
    Color(0xFFf5d46b) to Color(0xFFa67f1e), // Retador
)
