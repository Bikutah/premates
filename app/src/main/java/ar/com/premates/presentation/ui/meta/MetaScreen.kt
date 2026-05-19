package ar.com.premates.presentation.ui.meta

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ar.com.premates.presentation.ui.components.*
import ar.com.premates.presentation.viewmodel.meta.MetaUiState
import ar.com.premates.presentation.viewmodel.meta.MetaViewModel

// ── Mock data ─────────────────────────────────────────────────────────────

private data class MetaChamp(
    val initials: String,
    val color: ChampColor,
    val name: String,
    val tier: String,
    val winRate: String,
    val pickRate: String
)

private data class TierGroup(
    val tier: String,
    val tierColor: Color,
    val champs: List<MetaChamp>
)

private val TIER_GROUPS = listOf(
    TierGroup("S+", Color(0xFFFF4D6D), listOf(
        MetaChamp("VK", ChampColor.C0, "Veska",  "S+", "55.8%", "23.3%"),
        MetaChamp("NR", ChampColor.C1, "Nyrra",  "S+", "55.2%", "22.6%")
    )),
    TierGroup("S", Color(0xFFFF8C42), listOf(
        MetaChamp("TL", ChampColor.C2, "Talen",  "S",  "54.1%", "21.9%"),
        MetaChamp("MR", ChampColor.C3, "Mira",   "S",  "53.7%", "21.2%"),
        MetaChamp("KK", ChampColor.C4, "Karok",  "S",  "53.2%", "20.5%")
    )),
    TierGroup("A", Color(0xFFF5D46B), listOf(
        MetaChamp("SL", ChampColor.C5, "Solis",  "A",  "52.4%", "19.8%"),
        MetaChamp("AT", ChampColor.C6, "Aether", "A",  "52.1%", "19.1%"),
        MetaChamp("RY", ChampColor.C7, "Ryn",    "A",  "51.8%", "18.4%"),
        MetaChamp("VK", ChampColor.C0, "Veska",  "A",  "51.5%", "17.9%"),
        MetaChamp("NR", ChampColor.C1, "Nyrra",  "A",  "51.0%", "17.2%")
    )),
    TierGroup("B", Color(0xFF6DC7B8), listOf(
        MetaChamp("TL", ChampColor.C2, "Talen",  "B",  "50.2%", "16.5%"),
        MetaChamp("MR", ChampColor.C3, "Mira",   "B",  "49.8%", "16.0%"),
        MetaChamp("KK", ChampColor.C4, "Karok",  "B",  "49.3%", "15.4%"),
        MetaChamp("SL", ChampColor.C5, "Solis",  "B",  "48.9%", "14.8%")
    )),
    TierGroup("C", Color(0xFF7C9CD6), listOf(
        MetaChamp("AT", ChampColor.C6, "Aether", "C",  "47.6%", "14.0%"),
        MetaChamp("RY", ChampColor.C7, "Ryn",    "C",  "46.8%", "13.3%"),
        MetaChamp("VK", ChampColor.C0, "Veska",  "C",  "45.2%", "12.7%")
    ))
)

private val ROLES = listOf("Top", "JG", "Mid", "ADC", "Sup")

// ── Screen ────────────────────────────────────────────────────────────────

@Composable
fun MetaScreen(
    padding: PaddingValues = PaddingValues(),
    viewModel: MetaViewModel = viewModel()
) {
    val uiState    by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedRole by remember { mutableStateOf("Mid") }

    Column(
        Modifier
            .padding(padding)
            .fillMaxSize()
    ) {
        PrematesTopBar(
            title = {
                Text("Meta", style = MaterialTheme.typography.titleLarge)
            },
            actions = {
                PrematesIconButton(onClick = {}) {
                    Icon(PrematesIcons.Tune,   contentDescription = "Filtros")
                }
                PrematesIconButton(onClick = {}) {
                    Icon(PrematesIcons.Search, contentDescription = "Buscar")
                }
            }
        )
        Box(Modifier.weight(1f)) {
            when (uiState) {
                is MetaUiState.Loading -> PrematesLoaderScreen()
                is MetaUiState.Success -> MetaContent(
                    selectedRole = selectedRole,
                    onRoleSelect = { selectedRole = it }
                )
            }
        }
    }
}

@Composable
private fun MetaContent(selectedRole: String, onRoleSelect: (String) -> Unit) {
    LazyColumn(
        modifier       = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item { PatchInfoRow() }

        item {
            RoleTabsRow(
                selected = selectedRole,
                onSelect = onRoleSelect
            )
        }

        items(TIER_GROUPS, key = { it.tier }) { group ->
            TierCard(group = group)
        }

        item { Spacer(Modifier.height(12.dp)) }

        item { DetailedRankingSection(role = selectedRole) }
    }
}

// ── Patch info banner ─────────────────────────────────────────────────────

@Composable
private fun PatchInfoRow() {
    Surface(
        modifier         = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color            = MaterialTheme.colorScheme.surfaceContainerLow,
        shape            = MaterialTheme.shapes.medium,
        tonalElevation   = 1.dp
    ) {
        Row(
            modifier            = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment   = Alignment.CenterVertically
        ) {
            Icon(
                imageVector        = PrematesIcons.TrendingUp,
                contentDescription = null,
                tint               = MaterialTheme.colorScheme.primary,
                modifier           = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text  = "Parche 14.8 · LAS",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text  = "Datos de los últimos 7 días · Esmeralda+",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector        = PrematesIcons.ChevronRight,
                contentDescription = null,
                tint               = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier           = Modifier.size(20.dp)
            )
        }
    }
}

// ── Role tabs ─────────────────────────────────────────────────────────────

@Composable
private fun RoleTabsRow(selected: String, onSelect: (String) -> Unit) {
    LazyRow(
        contentPadding        = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(ROLES) { role ->
            PrematesFilterChip(
                label            = role,
                selected         = role == selected,
                onSelectedChange = { onSelect(role) }
            )
        }
    }
}

// ── Tier card ─────────────────────────────────────────────────────────────

@Composable
private fun TierCard(group: TierGroup) {
    Row(
        modifier          = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 10.dp),
        verticalAlignment = Alignment.Top
    ) {
        TierLabel(label = group.tier, color = group.tierColor)
        Spacer(Modifier.width(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(group.champs) { champ ->
                ChampTierCell(champ = champ, tierColor = group.tierColor)
            }
        }
    }
}

@Composable
private fun TierLabel(label: String, color: Color) {
    Box(
        contentAlignment = Alignment.Center,
        modifier         = Modifier
            .size(48.dp)
            .border(width = 2.dp, color = color, shape = RoundedCornerShape(12.dp))
    ) {
        Text(
            text          = label,
            color         = color,
            style         = MaterialTheme.typography.titleSmall,
            fontWeight    = FontWeight.ExtraBold,
            letterSpacing = (-0.5).sp
        )
    }
}

@Composable
private fun ChampTierCell(champ: MetaChamp, tierColor: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        ChampAvatar(
            initials = champ.initials,
            color    = champ.color,
            size     = ChampSize.S48,
            modifier = Modifier.border(2.dp, tierColor, RoundedCornerShape(12.dp))
        )
        Text(
            text  = champ.winRate,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = FontWeight.Medium
        )
    }
}

// ── Detailed ranking ──────────────────────────────────────────────────────

@Composable
private fun DetailedRankingSection(role: String) {
    val allChamps = remember(role) { TIER_GROUPS.flatMap { it.champs } }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SectionHeader(title = "Ranking detallado · $role")

        PrematesCard(
            modifier = Modifier.fillMaxWidth(),
            variant  = CardVariant.Outlined
        ) {
            allChamps.forEachIndexed { index, champ ->
                val tierColor = TIER_GROUPS.first { g -> g.tier == champ.tier }.tierColor
                RankingRow(
                    position  = index + 1,
                    champ     = champ,
                    tierColor = tierColor
                )
                if (index < allChamps.lastIndex) {
                    PremateDivider(modifier = Modifier.padding(start = 68.dp))
                }
            }
        }
    }
}

@Composable
private fun RankingRow(position: Int, champ: MetaChamp, tierColor: Color) {
    Row(
        modifier          = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text       = position.toString(),
            style      = MaterialTheme.typography.labelLarge,
            color      = when (position) {
                1    -> Color(0xFFF5D46B)
                2    -> Color(0xFF9AA5B1)
                3    -> Color(0xFFB08050)
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            },
            fontWeight = FontWeight.Bold,
            modifier   = Modifier.width(24.dp)
        )
        Spacer(Modifier.width(8.dp))

        ChampAvatar(initials = champ.initials, color = champ.color, size = ChampSize.S40)
        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text(
                text  = champ.name,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text       = "Tier ${champ.tier}",
                style      = MaterialTheme.typography.labelSmall,
                color      = tierColor,
                fontWeight = FontWeight.SemiBold
            )
        }

        StatColumn(value = champ.winRate,  label = "WR")
        Spacer(Modifier.width(16.dp))
        StatColumn(value = champ.pickRate, label = "PR")
    }
}

@Composable
private fun StatColumn(value: String, label: String) {
    Column(horizontalAlignment = Alignment.End) {
        Text(
            text       = value,
            style      = MaterialTheme.typography.labelLarge,
            color      = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Medium
        )
        Text(
            text  = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
