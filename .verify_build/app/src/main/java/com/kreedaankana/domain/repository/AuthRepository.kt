package com.kreedaankana.domain.repository

import kotlinx.coroutines.flow.Flow

data class LocalProfile(
    val teamId: String,
    val teamName: String,
    val village: String,
    val captainName: String
)

interface AuthRepository {
    fun observeProfile(): Flow<LocalProfile?>
    suspend fun signInLocal(teamName: String, village: String, captainName: String): LocalProfile
    suspend fun logout()
}
