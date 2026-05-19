package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class ChampColor { C0, C1, C2, C3, C4, C5, C6, C7 }

enum class ChampSize(val dp: Dp, val textSp: TextUnit) {
    S16(16.dp, 7.sp),
    S32(32.dp, 12.sp),
    S40(40.dp, 16.sp),
    S44(44.dp, 17.sp),
    S48(48.dp, 19.sp),
    S56(56.dp, 22.sp),
    S64(64.dp, 26.sp)
}

@Composable
fun ChampAvatar(
    initials: String,
    color: ChampColor = ChampColor.C0,
    size: ChampSize = ChampSize.S56,
    modifier: Modifier = Modifier
) {
    val (startColor, endColor) = champGradients[color.ordinal]
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size.dp)
            .clip(RoundedCornerShape(12.dp))
            .drawBehind {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(startColor, endColor),
                        start  = Offset.Zero,
                        end    = Offset(this.size.width, this.size.height)
                    )
                )
            }
    ) {
        Text(
            text       = initials,
            color      = Color.White,
            fontSize   = size.textSp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = (-1).sp
        )
    }
}

private val champGradients: List<Pair<Color, Color>> = listOf(
    Color(0xFF7B52E8) to Color(0xFF3A1A60), // C0 violet
    Color(0xFFCC5295) to Color(0xFF5A1A35), // C1 rose
    Color(0xFFCC5252) to Color(0xFF004A40), // C2 red
    Color(0xFF00A090) to Color(0xFF4A3000), // C3 teal
    Color(0xFFB88A00) to Color(0xFF0A3A18), // C4 amber
    Color(0xFF38A850) to Color(0xFF0F2A5A), // C5 green
    Color(0xFF3A7AC8) to Color(0xFF3A1A5A), // C6 blue
    Color(0xFFA050C0) to Color(0xFF251A5A), // C7 purple
)
