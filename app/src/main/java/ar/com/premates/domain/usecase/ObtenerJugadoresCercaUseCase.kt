package ar.com.premates.domain.usecase

import ar.com.premates.domain.model.JugadoresCerca
import ar.com.premates.domain.repository.CercaRepository

class ObtenerJugadoresCercaUseCase(
    private val repository: CercaRepository
) {
    suspend operator fun invoke(): JugadoresCerca = repository.obtenerJugadoresCerca()
}
