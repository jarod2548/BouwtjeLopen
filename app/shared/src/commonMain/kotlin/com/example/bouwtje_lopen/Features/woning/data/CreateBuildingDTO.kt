package com.example.bouwtje_lopen.Features.woning.data

import com.example.bouwtje_lopen.domain.BuildingType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateBuildingDTO(
    val naam: String,
    val adres: String,
    val type: BuildingType,
    @SerialName("project_id")
    val projectId: String
)
