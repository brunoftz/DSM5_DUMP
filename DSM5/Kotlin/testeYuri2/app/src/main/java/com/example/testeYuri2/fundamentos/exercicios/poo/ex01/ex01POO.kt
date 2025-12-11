package com.example.testeYuri2.fundamentos.exercicios.poo.ex01


fun main(){
    val calculadora = Calculadora(valor1= 10.0, valor2 = 5.0)
    println("Soma: ${calculadora.somar()}")
    println("Subtracao: ${calculadora.subtrair()}")
    println("Divisao: ${calculadora.dividir()}")
    println("Multiplicacao: ${calculadora.multiplicar()}")

}