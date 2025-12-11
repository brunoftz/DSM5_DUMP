package com.example.testeYuri2.model

class Calculadora (){

    fun somar(num1:Int, num2:Int): String{

        var res = num1 + num2
        return ("A soma de ${num1} e ${num2} é ${res}. ")

    }

    fun subtrair (num1:Int, num2:Int): String{
        var res = num1 - num2
        return ("A subtração de ${num1} por ${num2} é ${res}. ")
    }

    fun dividir(num1:Int, num2:Int): String{
        var res = num1 / num2
        return ("A divisão de ${num1} por ${num2} é ${res}. ")
    }

    fun multiplicar(num1:Int, num2:Int): String{
        var res = num1 * num2
        return ("A multiplicação de ${num1} por ${num2} é ${res}. ")
    }
}