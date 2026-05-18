package ar.com.premates.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ar.com.premates.domain.model.CampeonMain

@Composable
fun ChampMainCard(
    campeon: CampeonMain,
    modifier: Modifier = Modifier
) {
    PrematesCard(
        variant  = CardVariant.Filled,
        modifier = modifier.width(120.dp)
    ) {
        Column(
            modifier            = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ChampAvatar(
                initials = campeon.inicialesAvatar,
                color    = ChampColor.entries.getOrElse(campeon.colorIndex) { ChampColor.C0 },
                size     = ChampSize.S56
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text  = campeon.nombre,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
            Text(
                text  = "${campeon.porcentajeVictorias}% WR",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
