package com.rixosys.game.data.di

import com.rixosys.game.data.repository.GameRepositoryImpl
import com.rixosys.game.domain.repository.GameRepository
import org.koin.dsl.module

fun getGameDataModule() = module {
    factory <GameRepository>{
        GameRepositoryImpl(get())
    }
}
