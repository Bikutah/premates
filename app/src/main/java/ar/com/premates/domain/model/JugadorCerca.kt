package ar.com.premates.domain.model

data class JugadorCerca(
    val iniciales: String,
    val colorIndex: Int,   // índice de ChampColor (0-7)
    val nombre: String,
    val tierIndex: Int,    // índice de RankTier (0-9)
    val rangoLabel: String,
    val ciudad: String,
    val distanciaKm: Float,
    val enLinea: Boolean
)
