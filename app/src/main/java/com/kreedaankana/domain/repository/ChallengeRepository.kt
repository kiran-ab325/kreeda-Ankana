package com.kreedaankana.domain.repository

import com.kreedaankana.domain.model.Challenge
import com.kreedaankana.domain.model.ChallengeReply
import kotlinx.coroutines.flow.Flow

interface ChallengeRepository {
    fun observeChallenges(): Flow<List<Challenge>>
    suspend fun postChallenge(challenge: Challenge): Result<Unit>
    suspend fun acceptChallenge(reply: ChallengeReply): Result<Unit>
}
