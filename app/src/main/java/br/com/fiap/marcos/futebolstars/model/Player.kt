package br.com.fiap.marcos.futebolstars.model

data class Player(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val image: String,
    val additionalInfo1: String,
    val additionalInfo2: String,
    val additionalInfo3: String
)