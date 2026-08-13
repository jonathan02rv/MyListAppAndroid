package com.example.mylistapp.presentation.dishList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.mylistapp.domain.useCases.DishListUseCase

class DishListViewModel(
    private val dishListUseCase: DishListUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<DishListUiState>(DishListUiState.Loading)
    val uiState: StateFlow<DishListUiState> = _uiState.asStateFlow()

    fun load() {
        viewModelScope.launch {
            _uiState.value = DishListUiState.Loading
            runCatching { dishListUseCase() }
                .onSuccess { dishes -> _uiState.value = DishListUiState.Success(dishes) }
                .onFailure { e -> _uiState.value = DishListUiState.Error(e.message ?: "Unknown error") }
        }
    }
}