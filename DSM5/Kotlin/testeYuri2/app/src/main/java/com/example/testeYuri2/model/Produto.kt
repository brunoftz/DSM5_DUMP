package com.example.testeYuri2.model

class Produto (val nome:String, val preco:Double) {
    fun aplicarDesconto(desconto:Double):Double{
        val porcao = preco * desconto / 100
        val total = preco - porcao
        return total
    }
}