package ar.com.premates.domain.usecase

import ar.com.premates.domain.model.PartidaEnVivo
import ar.com.premates.domain.repository.LiveRepository

class ObtenerPartidaEnVivoUseCase(
    private val repository: LiveRepository
) {
    suspend operator fun invoke(): PartidaEnVivo = repository.obtenerPartidaEnVivo()
}
