package com.example.colorsearchapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ColorSearchScreen()
                }
            }
        }
    }
}

@Composable
fun ColorSearchScreen() {
    val colorMap = mapOf(
        "красный" to Color.Red,
        "зеленый" to Color.Green,
        "синий" to Color.Blue,
        "желтый" to Color.Yellow,
        "голубой" to Color.Cyan,
        "фиолетовый" to Color.Magenta,
        "черный" to Color.Black,
        "серый" to Color.Gray
    )

    var inputText by remember { mutableStateOf("") }
    var buttonColor by remember { mutableStateOf(Color.LightGray) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
    ) {
        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Введите название цвета") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val foundColor = colorMap[inputText.lowercase()]
                if (foundColor != null) {
                    buttonColor = foundColor
                } else {
                    Log.i("ColorSearch", "Цвет \"$inputText\" не найден")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
        ) {
            Text("Применить цвет")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text("Доступная палитра:", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp), // высота, чтобы ограничить размер сетки
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            content = {
                items(colorMap.entries.toList()) { (_, color) ->
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(color)
                    )
                }
            }
        )
    }
}