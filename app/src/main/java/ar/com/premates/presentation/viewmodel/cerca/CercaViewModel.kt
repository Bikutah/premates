package ar.com.premates.presentation.viewmodel.cerca

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.com.premates.data.repository.CercaRepositoryInMemoryImpl
import ar.com.premates.domain.model.JugadoresCerca
import ar.com.premates.domain.usecase.ObtenerJugadoresCercaUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface CercaUiState {
    data object Loading : CercaUiState
    data class  Success(val datos: JugadoresCerca) : CercaUiState
}

class CercaViewModel : ViewModel() {

    private val useCase = ObtenerJugadoresCercaUseCase(CercaRepositoryInMemoryImpl())

    private val _uiState = MutableStateFlow<CercaUiState>(CercaUiState.Loading)
    val uiState: StateFlow<CercaUiState> = _uiState.asStateFlow()

    init { cargarJugadores() }

    fun cargarJugadores() {
        viewModelScope.launch {
            _uiState.value = CercaUiState.Loading
            _uiState.value = runCatching { CercaUiState.Success(useCase()) }
                .getOrElse { CercaUiState.Loading }
        }
    }
}
