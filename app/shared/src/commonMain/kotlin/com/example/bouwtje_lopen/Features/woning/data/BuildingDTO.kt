package com.example.bouwtje_lopen.Features.woning.data

import com.example.bouwtje_lopen.domain.Building
import com.example.bouwtje_lopen.domain.BuildingType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BuildingDTO(
    val id: String,
    val naam: String,
    val adres: String,
    val type: BuildingType,
    val hasLogbook : Boolean,
    @SerialName("project_id")
    val projectId: String
) {
    fun toDomain() = Building(
        id = id,
        name = naam,
        address = adres,
        type = type,
        hasLogbook = hasLogbook,
        projectID = projectId
    )
}