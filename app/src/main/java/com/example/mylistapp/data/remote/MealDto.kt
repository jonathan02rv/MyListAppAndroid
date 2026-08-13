package com.example.mylistapp.data.remote
import com.squareup.moshi.Json

data class MealsResponseDto(
    @Json(name = "meals")
    val meals: List<MealDto>?
)
data class MealDto(
    @Json(name = "nombre")
    val name: String?,

    @Json(name = "pais")
    val country: String?,

    @Json(name = "imagen")
    val imagen: String?
)