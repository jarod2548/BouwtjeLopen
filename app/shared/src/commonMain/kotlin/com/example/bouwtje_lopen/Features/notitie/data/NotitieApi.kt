package com.example.bouwtje_lopen.Features.notitie.data

import com.example.bouwtje_lopen.ApiConfig
import com.example.bouwtje_lopen.domain.Notitie
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class NotitieApi(
    private val client: HttpClient
)  {
    suspend fun addNotitie(notitie : CreateNotitieDTO){
        return client.post(
            "${ApiConfig.BASE_URL}/notities"
        ){
            contentType(ContentType.Application.Json)
            setBody(notitie)
        }.body()
    }
    suspend fun getNotities(woningId : String) : List<Notitie>{
        return client.get(
            "${ApiConfig.BASE_URL}/notities/woningen/${woningId}"
        ).body<List<NotitieDTO>>().map { it.toDomain() }
    }
}