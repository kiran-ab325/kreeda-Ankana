package com.kreedaankana.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreedaankana.domain.model.Booking
import com.kreedaankana.domain.model.Challenge
import com.kreedaankana.domain.model.ChallengeReply
import com.kreedaankana.domain.model.ChallengeStatus
import com.kreedaankana.domain.model.Ground
import com.kreedaankana.domain.model.MatchResult
import com.kreedaankana.domain.model.Team
import com.kreedaankana.domain.repository.LocalProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID

data class KreedaUiState(
    val profile: LocalProfile? = null,
    val grounds: List<Ground> = emptyList(),
    val bookings: List<Booking> = emptyList(),
    val challenges: List<Challenge> = emptyList(),
    val scores: List<MatchResult> = emptyList(),
    val teams: List<Team> = emptyList(),
    val today: String = LocalDate.now().toString(),
    val snackbarMessage: String? = null
)

class KreedaViewModel(
    private val container: KreedaAppContainer
) : ViewModel() {
    private val _uiState = MutableStateFlow(KreedaUiState())
    val uiState: StateFlow<KreedaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            container.authRepository.observeProfile().collect { profile ->
                _uiState.update { it.copy(profile = profile) }
            }
        }
        viewModelScope.launch {
            container.groundRepository.observeGrounds().collect { grounds ->
                _uiState.update { it.copy(grounds = grounds) }
            }
        }
        viewModelScope.launch {
            container.groundRepository.observeBookings().collect { bookings ->
                _uiState.update { it.copy(bookings = bookings) }
            }
        }
        viewModelScope.launch {
            container.challengeRepository.observeChallenges().collect { challenges ->
                _uiState.update { it.copy(challenges = challenges) }
            }
        }
        viewModelScope.launch {
            container.scoreRepository.observeResults().collect { scores ->
                _uiState.update { it.copy(scores = scores) }
            }
        }
        viewModelScope.launch {
            container.teamRepository.observeTeams().collect { teams ->
                _uiState.update { it.copy(teams = teams) }
            }
        }
    }

    fun signIn(teamName: String, village: String, captainName: String) {
        if (teamName.isBlank() || village.isBlank() || captainName.isBlank()) {
            showMessage("Add team, village, and captain name.")
            return
        }
        viewModelScope.launch {
            val profile = container.authRepository.signInLocal(teamName, village, captainName)
            container.teamRepository.saveTeam(
                Team(
                    id = profile.teamId,
                    name = profile.teamName,
                    village = profile.village,
                    captainName = profile.captainName,
                    primarySport = "Volleyball"
                )
            )
            showMessage("Welcome, ${profile.teamName}.")
        }
    }

    fun bookSlot(groundId: String, hour: Int, sport: String) {
        val profile = uiState.value.profile
        if (profile == null) {
            showMessage("Login before booking a ground.")
            return
        }
        if (sport.isBlank()) {
            showMessage("Choose a sport for this slot.")
            return
        }
        viewModelScope.launch {
            val booking = Booking(
                id = UUID.randomUUID().toString(),
                groundId = groundId,
                teamId = profile.teamId,
                teamName = profile.teamName,
                date = uiState.value.today,
                startHour = hour,
                endHour = hour + 1,
                sport = sport.trim(),
                isSynced = false
            )
            container.groundRepository.bookSlot(booking)
                .onSuccess { showMessage("Slot booked for ${booking.startHour}:00.") }
                .onFailure { showMessage(it.message ?: "Could not book this slot.") }
        }
    }

    fun postChallenge(sport: String, targetDate: String) {
        val profile = uiState.value.profile
        if (profile == null) {
            showMessage("Login before posting a challenge.")
            return
        }
        if (sport.isBlank() || targetDate.isBlank()) {
            showMessage("Add sport and match date.")
            return
        }
        viewModelScope.launch {
            val challenge = Challenge(
                id = UUID.randomUUID().toString(),
                challengerTeamId = profile.teamId,
                challengerTeamName = profile.teamName,
                challengerVillage = profile.village,
                sport = sport.trim(),
                targetDate = targetDate.trim(),
                status = ChallengeStatus.OPEN,
                timestamp = System.currentTimeMillis()
            )
            container.challengeRepository.postChallenge(challenge)
                .onSuccess { showMessage("Challenge posted.") }
                .onFailure { showMessage("Saved locally. Remote sync can retry later.") }
        }
    }

    fun acceptChallenge(challengeId: String, message: String) {
        val profile = uiState.value.profile
        if (profile == null) {
            showMessage("Login before accepting a challenge.")
            return
        }
        viewModelScope.launch {
            val reply = ChallengeReply(
                challengeId = challengeId,
                teamId = profile.teamId,
                teamName = profile.teamName,
                captainName = profile.captainName,
                message = message
            )
            container.challengeRepository.acceptChallenge(reply)
                .onSuccess { showMessage("Match accepted by ${profile.teamName}.") }
                .onFailure { showMessage(it.message ?: "Could not accept challenge.") }
        }
    }

    fun addResult(sport: String, teamA: String, teamB: String, scoreA: String, scoreB: String) {
        val parsedA = scoreA.toIntOrNull()
        val parsedB = scoreB.toIntOrNull()
        if (sport.isBlank() || teamA.isBlank() || teamB.isBlank() || parsedA == null || parsedB == null) {
            showMessage("Add teams, sport, and numeric scores.")
            return
        }
        viewModelScope.launch {
            container.scoreRepository.addResult(
                MatchResult(
                    id = UUID.randomUUID().toString(),
                    sport = sport.trim(),
                    teamA = teamA.trim(),
                    teamB = teamB.trim(),
                    scoreA = parsedA,
                    scoreB = parsedB,
                    playedOn = uiState.value.today,
                    verifiedByBothCaptains = true
                )
            )
            showMessage("Score added to the ledger.")
        }
    }

    fun saveTeam(name: String, village: String, captain: String, sport: String) {
        if (name.isBlank() || village.isBlank() || captain.isBlank() || sport.isBlank()) {
            showMessage("Complete all team fields.")
            return
        }
        viewModelScope.launch {
            container.teamRepository.saveTeam(
                Team(
                    id = UUID.randomUUID().toString(),
                    name = name.trim(),
                    village = village.trim(),
                    captainName = captain.trim(),
                    primarySport = sport.trim()
                )
            )
            showMessage("Team saved.")
        }
    }

    fun logout() {
        viewModelScope.launch {
            container.authRepository.logout()
            showMessage("Logged out.")
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    private fun showMessage(message: String) {
        _uiState.update { it.copy(snackbarMessage = message) }
    }
}
