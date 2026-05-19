package ar.com.premates.presentation.viewmodel.meta

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface MetaUiState {
    data object Loading : MetaUiState
    data object Success : MetaUiState
}

class MetaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<MetaUiState>(MetaUiState.Loading)
    val uiState: StateFlow<MetaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            delay(800L)
            _uiState.value = MetaUiState.Success
        }
    }
}
