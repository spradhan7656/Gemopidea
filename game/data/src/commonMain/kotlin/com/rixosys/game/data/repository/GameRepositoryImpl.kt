package com.rixosys.game.data.repository

import com.rixosys.common.domain.model.Game
import com.rixosys.coreNetwork.apiService.ApiService
import com.rixosys.game.data.mappers.toDomainListOfGames
import com.rixosys.game.domain.repository.GameRepository

class GameRepositoryImpl(
    private val apiService: ApiService
) : GameRepository{
    override suspend fun getGames(): Result<List<Game>> {
        val result = apiService.getGames()
        return if(result.isSuccess){
            Result.success(result.getOrThrow().results.toDomainListOfGames())
        }else{
            Result.failure(result.exceptionOrNull()!!)
        }
    }
}