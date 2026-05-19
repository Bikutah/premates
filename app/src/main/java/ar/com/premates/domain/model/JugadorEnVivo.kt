package ar.com.premates.domain.model

data class JugadorEnVivo(
    val iniciales: String,
    val colorIndex: Int,      // índice de ChampColor (0-7)
    val nombre: String,
    val rol: String,
    val tierIndex: Int,       // índice de RankTier (0-9)
    val rangoLabel: String,
    val kda: String,
    val wr: String,
    val wrDestacado: Int = 0, // 1=bueno, -1=malo, 0=neutral
    val esVos: Boolean = false
)
