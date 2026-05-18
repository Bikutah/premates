package ar.com.premates.domain.usecase

import ar.com.premates.domain.model.Perfil
import ar.com.premates.domain.repository.HomeRepository

class ObtenerPerfilUseCase(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(): Perfil = repository.obtenerPerfil()
}
