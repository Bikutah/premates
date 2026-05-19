package ar.com.premates.domain.model

data class PartidaEnVivo(
    val timerDisplay: String,
    val modo: String,
    val mapa: String,
    val esRanked: Boolean,
    val oroAzul: String,
    val oroRojo: String,
    val ventajaOro: String,
    val equipoAzul: EquipoEnVivo,
    val equipoRojo: EquipoEnVivo
)
