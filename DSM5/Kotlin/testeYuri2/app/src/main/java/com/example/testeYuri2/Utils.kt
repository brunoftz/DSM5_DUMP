package com.example.testeYuri2

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

fun sayHello(name: String) {
    println("Olá, $name")
}

fun dayOfWeek(){
    val dayWeek = 3
    when(dayWeek)
    {
        1->println("Domingo")
        2->println("Segunda")
    }
}

