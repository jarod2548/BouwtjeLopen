package com.example.bouwtje_lopen.features.woning.data

import com.example.bouwtje_lopen.ApiConfig
import com.example.bouwtje_lopen.Features.woning.data.BuildingDTO
import com.example.bouwtje_lopen.Features.woning.data.CreateBuildingDTO
import com.example.bouwtje_lopen.domain.Building
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class WoningApi(
    private val client: HttpClient
)  {
    suspend fun getBuilding(woningId: String): Building {
        return client.get(
            "${ApiConfig.BASE_URL}/woningen/$woningId"
        ).body<BuildingDTO>().toDomain()
    }

    suspend fun addWoning(buildingDTO: CreateBuildingDTO){
        return client.post(
            "${ApiConfig.BASE_URL}/woningen"
        ){
            setBody(buildingDTO)
        }.body()
    }
}