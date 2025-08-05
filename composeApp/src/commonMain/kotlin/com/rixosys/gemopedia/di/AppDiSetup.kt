package com.rixosys.gemopedia.di

import com.rixosys.coreNetwork.di.getCoreNetworkModule
import com.rixosys.game.data.di.getGameDataModule
import com.rixosys.game.domain.di.getGameDomainModule
import com.rixosys.game.ui.di.getGameUiModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

fun initKoin(koinApplication: ((KoinApplication) -> Unit)? = null){
    startKoin {
         modules(
             getCoreNetworkModule(),
             getGameDataModule(),
             getGameUiModule(),
             getGameDomainModule()
         )
    }
}
