package com.example.mylistapp.data.remote

import retrofit2.http.GET

interface MealApi {

    @GET("/todos")
    suspend fun getMeals(): MealsResponseDto
}