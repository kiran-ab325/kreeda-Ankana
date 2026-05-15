package com.kreedaankana.data.repository

import com.kreedaankana.data.local.ChallengeDao
import com.kreedaankana.data.local.toEntity
import com.kreedaankana.data.remote.ChallengeRemoteDataSource
import com.kreedaankana.domain.model.Challenge
import com.kreedaankana.domain.model.ChallengeReply
import com.kreedaankana.domain.model.ChallengeStatus
import com.kreedaankana.domain.repository.ChallengeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ChallengeRepositoryImpl(
    private val challengeDao: ChallengeDao,
    private val remoteDataSource: ChallengeRemoteDataSource
) : ChallengeRepository {
    override fun observeChallenges(): Flow<List<Challenge>> =
        challengeDao.observeChallenges().map { challenges -> challenges.map { it.toDomain() } }

    override suspend fun postChallenge(challenge: Challenge): Result<Unit> = runCatching {
        challengeDao.upsert(challenge.toEntity())
        remoteDataSource.pushChallenge(challenge)
    }

    override suspend fun acceptChallenge(reply: ChallengeReply): Result<Unit> = runCatching {
        challengeDao.updateStatus(
            id = reply.challengeId,
            status = ChallengeStatus.ACCEPTED.name,
            acceptedByTeamName = reply.teamName
        )
    }
}
