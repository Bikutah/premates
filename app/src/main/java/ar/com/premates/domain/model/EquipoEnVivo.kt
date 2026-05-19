package ar.com.premates.domain.model

data class EquipoEnVivo(
    val esAzul: Boolean,
    val kills: Int,
    val promedioRango: String,
    val jugadores: List<JugadorEnVivo>
)
