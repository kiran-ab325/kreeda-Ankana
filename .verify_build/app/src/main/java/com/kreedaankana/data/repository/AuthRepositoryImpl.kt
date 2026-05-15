package com.kreedaankana.data.repository

import android.content.Context
import com.kreedaankana.domain.repository.AuthRepository
import com.kreedaankana.domain.repository.LocalProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import java.util.UUID

class AuthRepositoryImpl(context: Context) : AuthRepository {
    private val preferences = context.getSharedPreferences("kreeda_profile", Context.MODE_PRIVATE)
    private val profileFlow = MutableStateFlow(loadProfile())

    override fun observeProfile(): Flow<LocalProfile?> = profileFlow

    override suspend fun signInLocal(
        teamName: String,
        village: String,
        captainName: String
    ): LocalProfile {
        val profile = LocalProfile(
            teamId = UUID.randomUUID().toString(),
            teamName = teamName.trim(),
            village = village.trim(),
            captainName = captainName.trim()
        )
        preferences.edit()
            .putString("teamId", profile.teamId)
            .putString("teamName", profile.teamName)
            .putString("village", profile.village)
            .putString("captainName", profile.captainName)
            .apply()
        profileFlow.value = profile
        return profile
    }

    override suspend fun logout() {
        preferences.edit().clear().apply()
        profileFlow.value = null
    }

    private fun loadProfile(): LocalProfile? {
        val teamId = preferences.getString("teamId", null) ?: return null
        val teamName = preferences.getString("teamName", null) ?: return null
        val village = preferences.getString("village", null) ?: return null
        val captainName = preferences.getString("captainName", null) ?: return null
        return LocalProfile(teamId, teamName, village, captainName)
    }
}
