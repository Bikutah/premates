package ar.com.premates.data.repository

import ar.com.premates.domain.model.EquipoEnVivo
import ar.com.premates.domain.model.JugadorEnVivo
import ar.com.premates.domain.model.PartidaEnVivo
import ar.com.premates.domain.repository.LiveRepository
import kotlinx.coroutines.delay

class LiveRepositoryInMemoryImpl : LiveRepository {

    override suspend fun obtenerPartidaEnVivo(): PartidaEnVivo {
        delay(1000L)
        return PartidaEnVivo(
            timerDisplay = "18:42",
            modo         = "Solo/Duo",
            mapa         = "Grieta del Invocador",
            esRanked     = true,
            oroAzul      = "54.2k",
            oroRojo      = "45.8k",
            ventajaOro   = "+8.4k",
            equipoAzul   = EquipoEnVivo(
                esAzul        = true,
                kills         = 23,
                promedioRango = "Promedio: Esmeralda II",
                jugadores     = listOf(
                    JugadorEnVivo("TR", 0, "TopLaner99",   "Top", 6, "Diamante IV",   "5.2", "64%",  1),
                    JugadorEnVivo("JG", 1, "JungleKing",   "JG",  5, "Esmeralda I",   "4.8", "58%",  0),
                    JugadorEnVivo("MD", 2, "MidOrFeed",    "Mid", 6, "Diamante III",  "6.1", "71%",  1),
                    JugadorEnVivo("KD", 3, "MartínVI",     "ADC", 5, "Esmeralda II",  "5.5", "62%",  1, esVos = true),
                    JugadorEnVivo("RT", 4, "SoporteEnano", "Sup", 4, "Platino I",     "3.9", "55%",  0),
                )
            ),
            equipoRojo   = EquipoEnVivo(
                esAzul        = false,
                kills         = 18,
                promedioRango = "Promedio: Esmeralda III",
                jugadores     = listOf(
                    JugadorEnVivo("LR", 5, "IronTop",      "Top", 5, "Esmeralda III", "4.4", "53%",  0),
                    JugadorEnVivo("NM", 6, "RengarMain",   "JG",  6, "Diamante II",   "7.2", "69%",  1),
                    JugadorEnVivo("KM", 7, "YasuoEnjoyer", "Mid", 6, "Diamante IV",   "3.1", "48%", -1),
                    JugadorEnVivo("VK", 0, "ADCPobre",     "ADC", 4, "Platino II",    "4.6", "56%",  0),
                    JugadorEnVivo("SP", 1, "SuppDiff",     "Sup", 5, "Esmeralda IV",  "4.0", "60%",  1),
                )
            )
        )
    }
}
