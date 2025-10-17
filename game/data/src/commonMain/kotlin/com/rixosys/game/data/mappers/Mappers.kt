package com.rixosys.game.data.mappers

import com.rixosys.common.domain.model.Game
import com.rixosys.coreNetwork.model.game.Result


fun List<Result>.toDomainListOfGames(): List<Game> = map{
    Game(
        id = it.id,
        name = it.name,
        imageUrl = it.background_image
    )
}