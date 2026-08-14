package com.example.mylistapp.data
import com.example.mylistapp.data.remote.MealApi
import com.example.mylistapp.presentation.dishList.model.Dish
import javax.inject.Inject

class DishRepository @Inject constructor(
    private val api: MealApi
) {

    suspend fun getTypicalDishes(): List<Dish> {

        val response = api.getMeals()

        return response.meals.orEmpty().mapNotNull { dto ->

            val name = dto.name ?: return@mapNotNull null

            Dish(
                name = name,
                country = dto.country ?: "Unknown",
                imageUrl = dto.imagen ?: ""
            )
        }
    }
}