package com.example.mylistapp.presentation.dishList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mylistapp.domain.useCases.DishListUseCase

class DishListViewModelFactory(
    private val dishListUseCase: DishListUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DishListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DishListViewModel(dishListUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}