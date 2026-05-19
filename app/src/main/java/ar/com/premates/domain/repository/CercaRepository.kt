package ar.com.premates.domain.repository

import ar.com.premates.domain.model.JugadoresCerca

interface CercaRepository {
    suspend fun obtenerJugadoresCerca(): JugadoresCerca
}
