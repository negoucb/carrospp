package com.example.carrosapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cars")
data class Car(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nome: String,

    val marca: String,

    val foto: String = ""
)