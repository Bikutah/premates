package ar.com.premates.domain.model

data class RangoCompetitivo(
    val tier: String,
    val division: String,
    val lp: Int,
    val victorias: Int,
    val derrotas: Int
) {
    val porcentajeVictorias: Int
        get() = if (victorias + derrotas == 0) 0
                else victorias * 100 / (victorias + derrotas)

    val lpProgress: Float
        get() = (lp / 100f).coerceIn(0f, 1f)
}
