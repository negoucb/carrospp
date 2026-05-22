package com.example.carrosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.carrosapp.data.CarDatabase
import com.example.carrosapp.data.CarRepository
import com.example.carrosapp.ui.CarScreen
import com.example.carrosapp.viewmodel.CarViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            CarDatabase::class.java,
            "car_db"
        ).build()

        val repository = CarRepository(
            database.carDao()
        )

        val viewModel = CarViewModel(
            repository
        )

        setContent {

            CarScreen(viewModel)
        }
    }
}