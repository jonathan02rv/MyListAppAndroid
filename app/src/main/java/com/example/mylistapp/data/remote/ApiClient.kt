package com.example.mylistapp.data.remote

import com.example.mylistapp.data.remote.MealApi
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object ApiClient {

    private const val BASE_URL =
        "https://recipesfood-api-v1.free.beeceptor.com"

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    val mealApi: MealApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(
            MoshiConverterFactory.create(moshi)
        )
        .build()
        .create(MealApi::class.java)
}