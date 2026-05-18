package ar.com.premates.presentation.viewmodel.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.com.premates.data.repository.HomeRepositoryInMemoryImpl
import ar.com.premates.domain.model.Perfil
import ar.com.premates.domain.usecase.ObtenerPerfilUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class  Success(val perfil: Perfil) : HomeUiState
    data class  Error(val mensaje: String)  : HomeUiState
}

class HomeViewModel : ViewModel() {

    private val useCase = ObtenerPerfilUseCase(HomeRepositoryInMemoryImpl())

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init { cargarPerfil() }

    fun cargarPerfil() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            _uiState.value = runCatching { HomeUiState.Success(useCase()) }
                .getOrElse { HomeUiState.Error("No se pudo cargar el perfil") }
        }
    }
}
