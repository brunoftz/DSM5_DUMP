package com.example.testeYuri2.model

class Gato(nome:String):Animal(nome) {
    override fun emitirSom() {
        println("$nome faz miau!")
    }
}