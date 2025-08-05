package com.rixosys.game.domain.repository

import com.rixosys.game.domain.model.Game

interface GameRepository {

    suspend fun getGames(): Result<List<Game>>
}