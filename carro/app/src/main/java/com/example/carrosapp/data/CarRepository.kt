package com.example.carrosapp.data

import com.example.carrosapp.model.Car
import kotlinx.coroutines.flow.Flow

class CarRepository(
    private val dao: CarDao
) {

    val allCars: Flow<List<Car>> =
        dao.getAllCars()

    suspend fun addCar(car: Car) {
        dao.insertCar(car)
    }

    suspend fun deleteCar(car: Car) {
        dao.deleteCar(car)
    }
}