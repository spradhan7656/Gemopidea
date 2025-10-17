package com.rixosys.search.data.repository

import com.rixosys.common.domain.model.Game
import com.rixosys.coreNetwork.apiService.ApiService
import com.rixosys.search.domain.repository.SearchRepository

class SearchRepositoryImp(
   private val apiService: ApiService
): SearchRepository {
    override suspend fun search(q: String): Result<List<Game>> {

    }

}