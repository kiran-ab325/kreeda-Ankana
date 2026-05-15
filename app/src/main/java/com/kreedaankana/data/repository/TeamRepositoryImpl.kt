package com.kreedaankana.data.repository

import com.kreedaankana.data.local.TeamDao
import com.kreedaankana.data.local.toEntity
import com.kreedaankana.domain.model.Team
import com.kreedaankana.domain.repository.TeamRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TeamRepositoryImpl(
    private val teamDao: TeamDao
) : TeamRepository {
    override fun observeTeams(): Flow<List<Team>> =
        teamDao.observeTeams().map { teams -> teams.map { it.toDomain() } }

    override suspend fun saveTeam(team: Team) {
        teamDao.upsert(team.toEntity())
    }
}
