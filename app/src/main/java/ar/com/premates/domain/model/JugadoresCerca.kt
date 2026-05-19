package ar.com.premates.domain.model

data class JugadoresCerca(
    val pais: String,
    val ciudad: String,
    val servidor: String,
    val totalCerca: Int,
    val enLineaAhora: Int,
    val jugadores: List<JugadorCerca>
)
