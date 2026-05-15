package com.kreedaankana.domain.repository

import com.kreedaankana.domain.model.Team
import kotlinx.coroutines.flow.Flow

interface TeamRepository {
    fun observeTeams(): Flow<List<Team>>
    suspend fun saveTeam(team: Team)
}
