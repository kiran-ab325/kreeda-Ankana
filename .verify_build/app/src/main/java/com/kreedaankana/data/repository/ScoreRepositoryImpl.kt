package com.kreedaankana.data.repository

import com.kreedaankana.data.local.MatchHistoryDao
import com.kreedaankana.data.local.toEntity
import com.kreedaankana.domain.model.MatchResult
import com.kreedaankana.domain.repository.ScoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ScoreRepositoryImpl(
    private val matchHistoryDao: MatchHistoryDao
) : ScoreRepository {
    override fun observeResults(): Flow<List<MatchResult>> =
        matchHistoryDao.observeResults().map { results -> results.map { it.toDomain() } }

    override suspend fun addResult(result: MatchResult) {
        matchHistoryDao.upsert(result.toEntity())
    }
}
