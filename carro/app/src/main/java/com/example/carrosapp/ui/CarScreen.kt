package com.example.carrosapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.carrosapp.viewmodel.CarViewModel

@Composable
fun CarScreen(viewModel: CarViewModel) {

    val cars by viewModel.cars.collectAsState()

    var nome by remember {
        mutableStateOf("")
    }

    var marca by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        OutlinedTextField(
            value = nome,
            onValueChange = {
                nome = it
            },
            label = {
                Text("Nome do carro")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = marca,
            onValueChange = {
                marca = it
            },
            label = {
                Text("Marca")
            }
        )

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = {

                if (
                    nome.isNotEmpty() &&
                    marca.isNotEmpty()
                ) {

                    viewModel.addCar(
                        nome,
                        marca
                    )

                    nome = ""
                    marca = ""
                }
            }
        ) {

            Text("Cadastrar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(cars) { car ->

                CarItem(
                    car = car,

                    onDelete = {
                        viewModel.deleteCar(car)
                    }
                )
            }
        }
    }
}