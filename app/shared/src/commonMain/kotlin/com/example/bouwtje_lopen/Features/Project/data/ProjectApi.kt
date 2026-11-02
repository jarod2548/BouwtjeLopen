package com.example.bouwtje_lopen.features.Project.data

import com.example.bouwtje_lopen.ApiConfig
import com.example.bouwtje_lopen.Features.Project.data.CreateProjectDTO
import com.example.bouwtje_lopen.Features.woning.data.BuildingDTO
import com.example.bouwtje_lopen.domain.Building
import com.example.bouwtjelopen.domain.Project
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ProjectApi(
    private val client: HttpClient
) {
    suspend fun getBuildings(projectId: String): List<Building> {
        return client.get(
            "${ApiConfig.BASE_URL}/woningen/project/$projectId"
        ).body<List<BuildingDTO>>()
            .map { it.toDomain() }
    }

    suspend fun getProjects(): List<Project>{
        return client.get(
            "${ApiConfig.BASE_URL}/projects"
        ).body<List<ProjectDTO>>()
        .map{it.toDomain()}
    }

    suspend fun addProject(project: CreateProjectDTO) {
        client.post(
            "${ApiConfig.BASE_URL}/projects"
        ) {
            contentType(ContentType.Application.Json)
            setBody(project)
        }
    }
}