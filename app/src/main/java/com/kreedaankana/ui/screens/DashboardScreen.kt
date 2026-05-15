package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.kreedaankana.domain.model.ChallengeStatus
import com.kreedaankana.ui.KreedaUiState

@Composable
fun DashboardScreen(
    paddingValues: PaddingValues,
    uiState: KreedaUiState,
    onBookGround: () -> Unit,
    onPostChallenge: () -> Unit,
    onChallengeBoard: () -> Unit,
    onScoreWall: () -> Unit,
    onTeams: () -> Unit,
    onProfile: () -> Unit
) {
    val profile = uiState.profile
    val openChallenges = uiState.challenges.count { it.status == ChallengeStatus.OPEN }
    val pendingSync = uiState.bookings.count { !it.isSynced }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Command Center",
        subtitle = profile?.let { "${it.teamName} - ${it.village}" } ?: "Local profile"
    ) {
        VenuePreview()
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MetricCard("Grounds", uiState.grounds.size.toString(), Modifier.weight(1f))
            MetricCard("Open", openChallenges.toString(), Modifier.weight(1f))
            MetricCard("Queued", pendingSync.toString(), Modifier.weight(1f))
        }
        SectionLabel("Quick operations")
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            PrimaryButton("Book ground slot", onClick = onBookGround)
            SecondaryButton("Post open challenge", onClick = onPostChallenge)
            SecondaryButton("Challenge board", onClick = onChallengeBoard)
            SecondaryButton("Score wall ledger", onClick = onScoreWall)
            SecondaryButton("Team roster", onClick = onTeams)
            SecondaryButton("Profile settings", onClick = onProfile)
        }
    }
}
