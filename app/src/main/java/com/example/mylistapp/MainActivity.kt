package com.example.mylistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.mylistapp.data.DishRepository
import com.example.mylistapp.data.remote.ApiClient
import com.example.mylistapp.presentation.dishList.screen.DishListScreen
import com.example.mylistapp.presentation.dishList.DishListViewModel
import com.example.mylistapp.resources.MyListAppTheme
import com.example.mylistapp.domain.useCases.DishListUseCase
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyListAppTheme {
                DishListScreen()
            }
        }
    }
}