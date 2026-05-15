package com.kreedaankana.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.kreedaankana.domain.model.MatchResult

@Entity(tableName = "match_history")
data class MatchHistoryEntity(
    @PrimaryKey val id: String,
    val sport: String,
    val teamA: String,
    val teamB: String,
    val scoreA: Int,
    val scoreB: Int,
    val playedOn: String,
    val verifiedByBothCaptains: Int
) {
    fun toDomain(): MatchResult = MatchResult(
        id = id,
        sport = sport,
        teamA = teamA,
        teamB = teamB,
        scoreA = scoreA,
        scoreB = scoreB,
        playedOn = playedOn,
        verifiedByBothCaptains = verifiedByBothCaptains == 1
    )
}

fun MatchResult.toEntity(): MatchHistoryEntity = MatchHistoryEntity(
    id = id,
    sport = sport,
    teamA = teamA,
    teamB = teamB,
    scoreA = scoreA,
    scoreB = scoreB,
    playedOn = playedOn,
    verifiedByBothCaptains = if (verifiedByBothCaptains) 1 else 0
)
