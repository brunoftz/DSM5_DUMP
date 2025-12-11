package com.fatec.revisao.data

enum class HealthStatus {
    SAUDAVEL,
    RISCO,
    VACINACAO_PENDENTE
}

enum class CartaoCredito(
    var idBandeira:String,
    var cor: String
){
    VISA(idBandeira="011",cor="AZUL"),
    MASTER_CARD(idBandeira="012",cor="AMA"),
    ELO(idBandeira="013",cor="PRETO")
}