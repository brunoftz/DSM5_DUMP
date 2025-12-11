package com.example.testeYuri2.model

class Cachorro(nome:String):Animal(nome){
    override fun emitirSom(){
        println("$nome faz au-au!")
    }
}