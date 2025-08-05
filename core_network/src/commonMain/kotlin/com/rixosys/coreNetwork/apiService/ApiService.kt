package com.rixosys.coreNetwork.apiService

import com.rixosys.coreNetwork.model.game.GameResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.parameters

class ApiService(
    val httpClient : HttpClient
) {
    suspend fun getGames(): Result<GameResponse>{
       return try {
            val response = httpClient.get("api/games") {
                url{
                    parameter("key","90710a402f4a49cabc76e0ca2f3012db")
                }
            }.body<GameResponse>()
            print(response)
            Result.success(response)
        }catch (e: Exception){
           val errorMessage = when {
               e is io.ktor.client.plugins.ClientRequestException ||
                       e is io.ktor.client.plugins.ServerResponseException -> {
                   e.response.body()
               }
               else -> e.message ?: "Unknown error occurred"
           }
           Result.failure(e)
        }
    }
}