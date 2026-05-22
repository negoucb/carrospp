package com.example.carrosapp.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.carrosapp.model.Car

@Database(entities = [Car::class], version = 1)
abstract class CarDatabase : RoomDatabase() {

    abstract fun carDao(): CarDao
}