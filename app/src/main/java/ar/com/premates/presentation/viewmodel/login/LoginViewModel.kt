package ar.com.premates.presentation.viewmodel

import androidx.lifecycle.ViewModel
import ar.com.premates.data.repository.LoginRepositoryInMemoryImpl
import ar.com.premates.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface LoginUiState {
    data object Idle : LoginUiState
    data object Success : LoginUiState
    data class Error(val mensaje: String) : LoginUiState
}

class LoginViewModel : ViewModel() {

    private val useCase = LoginUseCase(LoginRepositoryInMemoryImpl())

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(usuario: String, password: String) {
        when {
            usuario.isBlank() || password.isBlank() ->
                _uiState.value = LoginUiState.Error("Completá todos los campos")
            useCase(usuario, password) ->
                _uiState.value = LoginUiState.Success
            else ->
                _uiState.value = LoginUiState.Error("Usuario o contraseña incorrectos")
        }
    }
}