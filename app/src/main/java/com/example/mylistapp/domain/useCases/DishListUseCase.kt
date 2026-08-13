package com.example.mylistapp.domain.useCases

import com.example.mylistapp.data.DishRepository
import com.example.mylistapp.presentation.dishList.model.Dish

class DishListUseCase(
    private val repository: DishRepository
) {

    suspend operator fun invoke(): List<Dish> {
        return repository.getTypicalDishes()
    }
}