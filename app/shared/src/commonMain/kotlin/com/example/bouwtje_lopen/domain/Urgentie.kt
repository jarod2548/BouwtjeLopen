package com.example.bouwtje_lopen.domain

import kotlinx.serialization.Serializable

@Serializable
enum class Urgentie {
    GEEN,
    LAAG,
    MIDDEL,
    HOOG
}