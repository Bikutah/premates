package ar.com.premates.data.repository

import ar.com.premates.domain.model.JugadorCerca
import ar.com.premates.domain.model.JugadoresCerca
import ar.com.premates.domain.repository.CercaRepository
import kotlinx.coroutines.delay

class CercaRepositoryInMemoryImpl : CercaRepository {

    override suspend fun obtenerJugadoresCerca(): JugadoresCerca {
        delay(1000L)
        return JugadoresCerca(
            pais         = "Argentina",
            ciudad       = "Buenos Aires",
            servidor     = "LAS",
            totalCerca   = 847,
            enLineaAhora = 312,
            jugadores    = listOf(
                JugadorCerca("VK", 0, "CABALancer",   6, "Diamante III",  "Buenos Aires", 2.4f,  true),
                JugadorCerca("YS", 1, "CórdobaMid",   5, "Esmeralda I",   "Córdoba",      8.0f,  true),
                JugadorCerca("TL", 2, "RosarioJG",    4, "Platino II",    "Rosario",      12.0f, false),
                JugadorCerca("KD", 3, "MendozaSup",   5, "Esmeralda IV",  "Mendoza",      18.0f, true),
                JugadorCerca("RT", 4, "TucuTop",      3, "Oro I",         "Tucumán",      24.0f, false),
                JugadorCerca("LR", 5, "PatagoniaADC", 6, "Diamante IV",   "Bariloche",    36.0f, true),
            )
        )
    }
}
