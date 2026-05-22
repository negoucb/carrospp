package com.example.carrosapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carrosapp.data.CarRepository
import com.example.carrosapp.model.Car
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CarViewModel(
    private val repository: CarRepository
) : ViewModel() {

    val cars: StateFlow<List<Car>> =
        repository.allCars.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addCar(
        nome: String,
        marca: String
    ) {

        viewModelScope.launch {

            repository.addCar(
                Car(
                    nome = nome,
                    marca = marca
                )
            )
        }
    }

    fun deleteCar(car: Car) {

        viewModelScope.launch {

            repository.deleteCar(car)
        }
    }
}