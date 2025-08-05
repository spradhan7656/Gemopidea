package com.rixosys.coreNetwork.di

import com.rixosys.coreNetwork.apiService.ApiService
import com.rixosys.coreNetwork.client.KtorClient
import org.koin.dsl.module

fun getCoreNetworkModule() = module {
    single { ApiService(httpClient = KtorClient.getInstance()) }
}