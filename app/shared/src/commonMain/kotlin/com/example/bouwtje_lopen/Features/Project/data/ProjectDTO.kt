package com.example.bouwtje_lopen.features.Project.data

import com.example.bouwtjelopen.domain.Project
import kotlinx.serialization.Serializable

@Serializable
data class ProjectDTO(
    val id: String,
    val name: String
) {
    fun toDomain() = Project(
        id = id,
        name = name
    )
}
