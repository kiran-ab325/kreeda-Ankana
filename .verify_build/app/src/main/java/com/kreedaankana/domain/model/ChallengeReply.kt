package com.kreedaankana.domain.model

data class ChallengeReply(
    val challengeId: String,
    val teamId: String,
    val teamName: String,
    val captainName: String,
    val message: String
)
