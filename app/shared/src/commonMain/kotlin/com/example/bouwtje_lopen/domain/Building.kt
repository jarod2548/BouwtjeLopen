package com.example.bouwtje_lopen.domain

data class Building(
    val id : String,
    val name : String,
    val address : String,
    val type : BuildingType,
    val hasLogbook : Boolean,
    val projectID : String
)
