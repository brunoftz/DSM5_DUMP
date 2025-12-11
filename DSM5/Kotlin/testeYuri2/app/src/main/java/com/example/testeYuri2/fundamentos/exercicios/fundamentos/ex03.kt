package com.example.testeYuri2.fundamentos.exercicios.fundamentos

fun main(){
    val palavras = listOf("Kotlin", "Android", "Mobile", "Jetpack", "Java")

    palavras
        .filter{ it.contains("a", ignoreCase=true) }
        .forEach{println(it)}
}