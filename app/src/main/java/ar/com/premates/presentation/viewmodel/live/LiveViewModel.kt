package ar.com.premates.presentation.viewmodel.live

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.com.premates.data.repository.LiveRepositoryInMemoryImpl
import ar.com.premates.domain.model.PartidaEnVivo
import ar.com.premates.domain.usecase.ObtenerPartidaEnVivoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface LiveUiState {
    data object Loading : LiveUiState
    data class  Success(val partida: PartidaEnVivo) : LiveUiState
}

class LiveViewModel : ViewModel() {

    private val useCase = ObtenerPartidaEnVivoUseCase(LiveRepositoryInMemoryImpl())

    private val _uiState = MutableStateFlow<LiveUiState>(LiveUiState.Loading)
    val uiState: StateFlow<LiveUiState> = _uiState.asStateFlow()

    init { cargarPartida() }

    fun cargarPartida() {
        viewModelScope.launch {
            _uiState.value = LiveUiState.Loading
            _uiState.value = runCatching { LiveUiState.Success(useCase()) }
                .getOrElse { LiveUiState.Loading }
        }
    }
}
