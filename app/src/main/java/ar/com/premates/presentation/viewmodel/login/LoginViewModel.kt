package ar.com.premates.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.com.premates.data.repository.LoginRepositoryInMemoryImpl
import ar.com.premates.domain.usecase.LoginUseCase
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface LoginUiState {
    data object Idle    : LoginUiState
    data object Loading : LoginUiState
    data object Success : LoginUiState
    data class  Error(val mensaje: String) : LoginUiState
}

class LoginViewModel : ViewModel() {

    private val useCase = LoginUseCase(LoginRepositoryInMemoryImpl())

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(usuario: String, password: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            delay(1200L)
            _uiState.value = when {
                usuario.isBlank() || password.isBlank() ->
                    LoginUiState.Error("Completá todos los campos")
                useCase(usuario, password) ->
                    LoginUiState.Success
                else ->
                    LoginUiState.Error("Usuario o contraseña incorrectos")
            }
        }
    }

    fun loginConCuentaExterna() {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            delay(1200L)
            _uiState.value = LoginUiState.Success
        }
    }
}
