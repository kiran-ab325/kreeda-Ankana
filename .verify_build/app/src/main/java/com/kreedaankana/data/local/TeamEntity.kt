package com.kreedaankana.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.kreedaankana.domain.model.Team

@Entity(tableName = "teams")
data class TeamEntity(
    @PrimaryKey val id: String,
    val name: String,
    val village: String,
    val captainName: String,
    val primarySport: String
) {
    fun toDomain(): Team = Team(
        id = id,
        name = name,
        village = village,
        captainName = captainName,
        primarySport = primarySport
    )
}

fun Team.toEntity(): TeamEntity = TeamEntity(
    id = id,
    name = name,
    village = village,
    captainName = captainName,
    primarySport = primarySport
)
