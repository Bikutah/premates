package ar.com.premates.data.repository

import ar.com.premates.domain.model.CampeonMain
import ar.com.premates.domain.model.Partida
import ar.com.premates.domain.model.Perfil
import ar.com.premates.domain.model.RangoCompetitivo
import ar.com.premates.domain.repository.HomeRepository
import kotlinx.coroutines.delay

class HomeRepositoryInMemoryImpl : HomeRepository {

    override suspend fun obtenerPerfil(): Perfil {
        delay(900L)
        return Perfil(
            nombre = "MartínVI",
            tag    = "LAS",
            nivel  = 187,
            rangoSolo = RangoCompetitivo(
                tier      = "Esmeralda",
                division  = "II",
                lp        = 62,
                victorias = 47,
                derrotas  = 31
            ),
            campeones = listOf(
                CampeonMain("Viego",  "VI", 0, 68),
                CampeonMain("Kayn",   "KN", 3, 64),
                CampeonMain("Lux",    "LX", 5, 59),
                CampeonMain("Thresh", "TH", 2, 55),
                CampeonMain("Jinx",   "JX", 1, 52),
            ),
            partidas = listOf(
                Partida("Viego",  "Victoria", 8,  2, 11, 28, "VI", 0, "Solo/Duo", "Hace 1 h"),
                Partida("Kayn",   "Victoria", 12, 4, 6,  32, "KN", 3, "Solo/Duo", "Hace 3 h"),
                Partida("Jinx",   "Derrota",  3,  7, 9,  24, "JX", 1, "Flex",     "Ayer"),
                Partida("Lux",    "Victoria", 6,  3, 15, 18, "LX", 5, "ARAM",     "Ayer"),
                Partida("Thresh", "Derrota",  5,  9, 4,  36, "TH", 2, "Solo/Duo", "Hace 2 d"),
            )
        )
    }
}
