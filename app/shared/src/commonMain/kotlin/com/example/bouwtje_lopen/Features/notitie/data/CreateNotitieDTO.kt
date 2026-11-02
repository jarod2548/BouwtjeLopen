package com.example.bouwtje_lopen.Features.notitie.data

import com.example.bouwtje_lopen.domain.Urgentie
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class CreateNotitieDTO(
    @SerialName("woning_id")
    val woningId: String,
    val titel: String,
    val urgentie: Urgentie,
    val tekst: String,
    @SerialName("foto_base64")
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val fotoBase64: String? = null
)
