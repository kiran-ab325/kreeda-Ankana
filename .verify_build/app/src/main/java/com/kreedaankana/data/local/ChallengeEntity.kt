package com.kreedaankana.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.kreedaankana.domain.model.Challenge
import com.kreedaankana.domain.model.ChallengeStatus

@Entity(tableName = "challenges")
data class ChallengeEntity(
    @PrimaryKey val id: String,
    val challengerTeamId: String,
    val challengerTeamName: String,
    val challengerVillage: String,
    val sport: String,
    val targetDate: String,
    val status: String,
    val timestamp: Long,
    val acceptedByTeamName: String?
) {
    fun toDomain(): Challenge = Challenge(
        id = id,
        challengerTeamId = challengerTeamId,
        challengerTeamName = challengerTeamName,
        challengerVillage = challengerVillage,
        sport = sport,
        targetDate = targetDate,
        status = ChallengeStatus.valueOf(status),
        timestamp = timestamp,
        acceptedByTeamName = acceptedByTeamName
    )
}

fun Challenge.toEntity(): ChallengeEntity = ChallengeEntity(
    id = id,
    challengerTeamId = challengerTeamId,
    challengerTeamName = challengerTeamName,
    challengerVillage = challengerVillage,
    sport = sport,
    targetDate = targetDate,
    status = status.name,
    timestamp = timestamp,
    acceptedByTeamName = acceptedByTeamName
)
