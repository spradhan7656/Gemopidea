package com.rixosys.search.domain.repository

import com.rixosys.common.domain.model.Game

interface SearchRepository {
    suspend fun search(q:String): Result<List<Game>>
}