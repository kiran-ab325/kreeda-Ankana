package com.kreedaankana.domain.model

data class MatchResult(
    val id: String,
    val sport: String,
    val teamA: String,
    val teamB: String,
    val scoreA: Int,
    val scoreB: Int,
    val playedOn: String,
    val verifiedByBothCaptains: Boolean
)
