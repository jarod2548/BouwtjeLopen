package com.example.bouwtje_lopen.Features.notitie.data

import com.example.bouwtje_lopen.domain.Notitie
import com.example.bouwtje_lopen.domain.Urgentie
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NotitieDTO(
    val id : String,
    @SerialName("woning_id")
    val woningId: String,
    val titel: String,
    val tekst: String,
    val urgentie: Urgentie
){
    fun toDomain() = Notitie(
        id = id,
        titel = titel,
        tekst = tekst,
        Urgentie = urgentie,
        woningID = woningId
    )
}


