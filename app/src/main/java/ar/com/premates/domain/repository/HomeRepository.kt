package ar.com.premates.domain.repository

import ar.com.premates.domain.model.Perfil

interface HomeRepository {
    suspend fun obtenerPerfil(): Perfil
}
