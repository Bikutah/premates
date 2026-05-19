package ar.com.premates.domain.repository

import ar.com.premates.domain.model.PartidaEnVivo

interface LiveRepository {
    suspend fun obtenerPartidaEnVivo(): PartidaEnVivo
}
