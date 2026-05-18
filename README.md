# Premates

**Tu compañero de invocador para League of Legends en Argentina.**
Stats, partidas y meta en tiempo real — construido con Kotlin, Jetpack Compose y Clean Architecture.

> Proyecto académico — Taller de Nuevas Tecnologías 2026  
> Universidad Nacional de la Patagonia San Juan Bosco

---

## ¿Qué es Premates?

Premates es una app móvil Android orientada a la comunidad de LoL de la región **LAS (Latin America South)**. Permite a los jugadores consultar su historial de partidas, explorar el meta por parche, encontrar jugadores cercanos por provincia y seguir partidas en vivo.

---

## Pantallas

| Pantalla | Descripción |
|---|---|
| **Login** | Autenticación con cuenta Riot / Google |
| **Inicio** | Rango actual, campeones principales e historial reciente |
| **En vivo** | Seguimiento de una partida en curso con stats por jugador |
| **Cerca** | Mapa de Argentina con jugadores cercanos filtrables por rango y rol |
| **Meta** | Tier list por parche y posición (Top, JG, Mid, ADC, Sup) |

---

## Stack tecnológico

| Capa | Tecnología |
|---|---|
| Lenguaje | Kotlin |
| UI | Jetpack Compose + Material Design 3 |
| Navegación | Navigation Compose |
| Estado | ViewModel + StateFlow |
| Backend / API | Riot Games API (HTTP Client) |
| Autenticación | Firebase Auth (Google) |
| Arquitectura | Clean Architecture (Domain / Data / Presentation) |

---

## Arquitectura

El proyecto sigue los principios de **Clean Architecture**, separando el código en tres capas con dependencias que apuntan siempre hacia adentro (hacia `domain`).

```
app/
└── src/main/java/ar/com/premates/
    ├── domain/               ← Lógica de negocio pura. Sin dependencias de Android.
    │   ├── model/            ← Entidades (Partida, Invocador, Campeon…)
    │   ├── repository/       ← Interfaces que definen los contratos de datos
    │   └── usecase/          ← Un caso de uso por acción de negocio
    │
    ├── data/                 ← Implementaciones concretas. Conoce el mundo exterior.
    │   ├── remote/
    │   │   ├── api/          ← Interfaces de Retrofit (@GET, @POST…)
    │   │   └── dto/          ← Data Transfer Objects (respuesta JSON de la API)
    │   ├── local/            ← Fuentes en memoria (mocks durante desarrollo)
    │   └── repository/       ← Implementaciones de las interfaces de domain
    │                            + mapeo DTO → modelo de dominio
    │
    └── presentation/         ← Todo lo visible. Depende de domain, nunca de data.
        ├── ui/               ← Composables organizados por pantalla
        └── viewmodel/        ← ViewModels + UiState sellado por pantalla
```

### Flujo de datos

```
Composable
    │  observa StateFlow
    ▼
ViewModel
    │  invoca
    ▼
UseCase             ← única responsabilidad, sin estado
    │  usa interfaz
    ▼
Repository (interfaz en domain)
    │  implementada por
    ▼
RepositoryImpl (en data)
    │  llama a
    ▼
RiotApiService / InMemoryDataSource
```

### ¿Por qué esta separación?

- **`domain` no sabe nada de Retrofit, Firebase ni Android.** Sus clases son Kotlin puro y son testeables sin emulador.
- **`data` no sabe nada de Compose.** Cuando la Riot API reemplaza al mock en memoria, solo cambia la implementación del repositorio — el ViewModel y los casos de uso no se tocan.
- **`presentation` no accede nunca a `data` directamente.** Solo habla con `domain` a través de los casos de uso.

---

## Ejemplo: agregar una nueva funcionalidad

Para agregar "buscar invocador por nombre":

1. **`domain/model/`** → `Invocador.kt` con los campos necesarios
2. **`domain/repository/`** → `InvocadorRepository.kt` (interfaz con `suspend fun buscar(nombre: String): Invocador`)
3. **`domain/usecase/`** → `BuscarInvocadorUseCase.kt`
4. **`data/remote/dto/`** → `InvocadorDto.kt` + función `toDomain()`
5. **`data/repository/`** → `InvocadorRepositoryImpl.kt` que implementa la interfaz y llama a Retrofit
6. **`presentation/viewmodel/`** → `BuscarViewModel.kt` con su `UiState`
7. **`presentation/ui/`** → `BuscarScreen.kt` con el Composable

---

## Convenciones del proyecto

- Los **Composables** se nombran en `PascalCase` y reciben lambdas para eventos (`onLoginSuccess: () -> Unit`)
- Cada pantalla tiene su propio **`UiState` sellado** (`Idle`, `Loading`, `Success`, `Error`)
- Los **DTOs** viven solo en `data` y nunca se exponen a `presentation`
- Los **mocks en memoria** implementan la misma interfaz que la implementación real, por lo que son intercambiables sin cambiar nada en `domain` ni `presentation`

---

## Cómo correr el proyecto

1. Clonar el repositorio
2. Abrir con **Android Studio Meerkat** o superior
3. Agregar `google-services.json` en `app/` (no incluido en el repo)
4. Sync de Gradle → Run

> Las pantallas funcionan con datos mockeados en memoria. No se requiere API key de Riot para correr la app en esta etapa.

---

## Releases

| Release | Contenido                                                                                   |
|---|---------------------------------------------------------------------------------------------|
| **R1 — Entrega #1** | Login (XML), Home básico, Historial con RecyclerView                                        |
| **R2 — Entrega #2** | Migración a Compose, Clean Architecture, Login + Home + Historial + Meta (datos en memoria) |
| **R3 — Entrega #3** | No definido, todavia.                                                                       |
