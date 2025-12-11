package com.example.testeYuri2.fundamentos

import com.example.testeYuri2.model.Animal
import com.example.testeYuri2.model.Cachorro
import com.example.testeYuri2.model.DiaSemana
import com.example.testeYuri2.model.Gato
import com.example.testeYuri2.model.Pessoa
import com.example.testeYuri2.model.Produto
import com.example.testeYuri2.model.Usuario

fun main(){
    //Objeto (instância de classe)
    val pessoa = Pessoa("João", 30)
    println("Nome da pessoa: "+ pessoa.nome)
    println("Idade da pessoa: "+ pessoa.idade)
    pessoa.fazerAniversario()

    println("--------------------------------")
    val meuAnimal: Animal = Cachorro(nome="Rex")
    val meuOutroAnimal: Animal = Gato(nome="Félix")
    meuAnimal.emitirSom()
    meuOutroAnimal.emitirSom()
    println("--------------------------------")

    val usuario1 = Usuario("Yuri",25)
    println(usuario1)
    val usuarioAtualizado = usuario1.copy(idade = 26)
    println(usuarioAtualizado)

    val hoje = DiaSemana.QUARTA
    println("Hoje e ${hoje.name}")
    println("Hoje e ${hoje.sigla}")
    println("--------------------------")

    val carro = Produto("Carro",1000.00)
    println("Preco de ${carro.nome}: ${carro.preco}")
    println("Preco de ${carro.nome} após o desconto de 10%: ${carro.aplicarDesconto(10.00)}")
}