package com.kreedaankana.domain.repository

import com.kreedaankana.domain.model.MatchResult
import kotlinx.coroutines.flow.Flow

interface ScoreRepository {
    fun observeResults(): Flow<List<MatchResult>>
    suspend fun addResult(result: MatchResult)
}
