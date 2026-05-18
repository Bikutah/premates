package ar.com.premates.domain.model

data class Perfil(
    val nombre: String,
    val tag: String,
    val nivel: Int,
    val rangoSolo: RangoCompetitivo,
    val campeones: List<CampeonMain>,
    val partidas: List<Partida>
)
