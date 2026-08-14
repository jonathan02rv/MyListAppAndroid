package com.example.mylistapp.domain.useCases

import com.example.mylistapp.data.DishRepository
import com.example.mylistapp.presentation.dishList.model.Dish
import javax.inject.Inject

class DishListUseCase @Inject constructor(
    private val repository: DishRepository
) {

    suspend operator fun invoke(): List<Dish> {
        return repository.getTypicalDishes()
    }
}