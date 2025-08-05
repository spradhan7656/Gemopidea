package com.rixosys.game.domain.di

import com.rixosys.game.domain.useCases.GetGameUseCases
import org.koin.dsl.module

fun getGameDomainModule() = module{
    factory { GetGameUseCases(gameRepository = get()) }
}