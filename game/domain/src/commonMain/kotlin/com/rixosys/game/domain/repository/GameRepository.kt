package com.rixosys.game.domain.repository

import com.rixosys.common.domain.model.Game


interface GameRepository {
    suspend fun getGames(): Result<List<Game>>
}