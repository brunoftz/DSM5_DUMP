package com.example.testeYuri2.fundamentos.exercicios.poo.ex02

open class Animal(val nome:String) {
    open fun emitirSom(){
        println("O animal faz um som.")
    }
}

class Cachorro(nome:String): Animal(nome){
    override fun emitirSom(){
       println("${nome} faz au-au!")
    }

}
class Gato(nome:String): Animal(nome){
    override fun emitirSom() {
        println("${nome} faz miau")
    }
}