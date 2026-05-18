package ar.com.premates.domain.model

data class Partida(
    val campeon: String,
    val resultado: String,
    val kills: Int,
    val muertes: Int,
    val asistencias: Int,
    val duracionMinutos: Int,
    val inicialesAvatar: String = campeon.take(2).uppercase(),
    val colorIndex: Int = 0,
    val modo: String = "Solo/Duo",
    val cuando: String = "Reciente"
)
