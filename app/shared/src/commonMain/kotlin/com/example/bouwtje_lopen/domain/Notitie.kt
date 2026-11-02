package com.example.bouwtje_lopen.domain

data class Notitie(
    val id : String,
    val titel : String,
    val tekst : String,
    val Urgentie : Urgentie,
    val woningID : String
)
