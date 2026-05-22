package com.example.carrosapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.carrosapp.model.Car

@Composable
fun CarItem(
    car: Car,
    onDelete: (Car) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),

            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row {

                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(Color.LightGray)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(text = car.nome)

                    Text(text = car.marca)
                }
            }

            IconButton(
                onClick = {
                    onDelete(car)
                }
            ) {

                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Excluir"
                )
            }
        }
    }
}