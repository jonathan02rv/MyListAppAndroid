package com.example.mylistapp.presentation.dishList

import com.example.mylistapp.presentation.dishList.model.Dish

sealed class DishListUiState {
    data object Loading : DishListUiState()
    data class Success(val dishes: List<Dish>) : DishListUiState()
    data class Error(val message: String) : DishListUiState()
}