package com.rixosys.coreNetwork.client

import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClient {

    fun getInstance(): HttpClient = HttpClient{

        install(ContentNegotiation){
            json(json= Json{
                ignoreUnknownKeys = true
            })
        }

//        https://api.rawg.io/api/games?key=90710a402f4a49cabc76e0ca2f3012db
        install(DefaultRequest){
            url{
                host = "api.rawg.io"
                protocol = URLProtocol.HTTPS
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
            }
        }

        install(HttpTimeout){
            socketTimeoutMillis = 5000
            connectTimeoutMillis = 5000
            requestTimeoutMillis = 5000
        }

    }
}