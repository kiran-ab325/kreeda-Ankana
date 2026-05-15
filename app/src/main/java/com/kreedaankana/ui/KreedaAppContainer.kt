package com.kreedaankana.ui

import com.kreedaankana.domain.repository.AuthRepository
import com.kreedaankana.domain.repository.ChallengeRepository
import com.kreedaankana.domain.repository.GroundRepository
import com.kreedaankana.domain.repository.ScoreRepository
import com.kreedaankana.domain.repository.TeamRepository

data class KreedaAppContainer(
    val authRepository: AuthRepository,
    val groundRepository: GroundRepository,
    val challengeRepository: ChallengeRepository,
    val scoreRepository: ScoreRepository,
    val teamRepository: TeamRepository
)
