package com.kreedaankana.domain.model

enum class ChallengeStatus {
    OPEN,
    ACCEPTED,
    CLOSED
}

data class Challenge(
    val id: String,
    val challengerTeamId: String,
    val challengerTeamName: String,
    val challengerVillage: String,
    val sport: String,
    val targetDate: String,
    val status: ChallengeStatus,
    val timestamp: Long,
    val acceptedByTeamName: String? = null
)
