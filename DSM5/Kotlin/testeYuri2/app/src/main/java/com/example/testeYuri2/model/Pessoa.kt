package com.example.testeYuri2.model

class Pessoa(
    val nome:String,
    var idade:Int
//    val idadeNullable:Int?,
//    val sobrenome:String = ""
) {

    fun fazerAniversario(){
        var novaidade = idade++
        println("Feliz aniversario, sua idade é ${novaidade}.")
    }
    fun Atirar(caliber: Double){

        if(caliber==12.00){
            println("POW tchk tchk POW thck tchk")
        }
        else if (caliber==0.50){
            println("pá pá pá pá")
        }
    }
}