package com.example.testeYuri2.fundamentos.exercicios.poo.ex02

import com.example.testeYuri2.fundamentos.exercicios.poo.ex02.Cachorro


fun main(){
    val animal = Animal(nome="Animal")
    animal.emitirSom()

    val cachorro = Cachorro(nome="totó")
    cachorro.emitirSom()

    val gato= Gato(nome="Bichano")
    gato.emitirSom()

}