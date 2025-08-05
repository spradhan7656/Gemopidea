package com.rixosys.game.data.mappers

import com.rixosys.coreNetwork.model.game.Result
import com.rixosys.game.domain.model.Game

fun List<Result>.toDomainListOfGames(): List<Game> = map{
    Game(
        id = it.id,
        name = it.name,
        imageUrl = it.background_image
    )
}