package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.PeopleAlt
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ar.com.premates.R

// ── Logo de la app (ícono del launcher) ──────────────────────────────
@Composable
fun PrematesLogoIcon(modifier: Modifier = Modifier) {
    Icon(
        painter           = painterResource(R.mipmap.ic_launcher_foreground),
        contentDescription = null,
        modifier          = modifier.clip(RoundedCornerShape(16.dp)),
        tint              = Color.Unspecified,
    )
}

// ── Todos los demás iconos — Material Design Icons ────────────────────
object PrematesIcons {

    // Login / Auth
    val Riot          = Icons.Filled.SportsEsports
    val Google        = Icons.Filled.AccountCircle

    // Navegación inferior
    val Home          = Icons.Filled.Home
    val Live          = Icons.Filled.Sensors
    val Nearby        = Icons.Filled.PeopleAlt
    val Meta          = Icons.Filled.EmojiEvents

    // Estados / feedback
    val Build         = Icons.Filled.Build

    // Acciones comunes
    val Search        = Icons.Outlined.Search
    val ArrowBack     = Icons.AutoMirrored.Filled.ArrowBack
    val ChevronRight  = Icons.AutoMirrored.Filled.KeyboardArrowRight
    val Close         = Icons.Filled.Close
    val ExpandMore    = Icons.Filled.ExpandMore
    val ExpandLess    = Icons.Filled.ExpandLess
    val Logout        = Icons.AutoMirrored.Filled.ExitToApp
    val More          = Icons.Filled.MoreHoriz
    val Notifications = Icons.Outlined.Notifications
    val TrendingUp    = Icons.Filled.TrendingUp
    val Tune          = Icons.Filled.Tune
    val Visibility    = Icons.Filled.Visibility
    val VisibilityOff = Icons.Filled.VisibilityOff
}
