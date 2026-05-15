package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreedaankana.domain.model.Challenge
import com.kreedaankana.domain.model.ChallengeStatus
import com.kreedaankana.ui.theme.MutedText

@Composable
fun ChallengeBoardScreen(
    paddingValues: PaddingValues,
    challenges: List<Challenge>,
    onBack: () -> Unit,
    onPost: () -> Unit,
    onOpenChallenge: (String) -> Unit
) {
    ScreenColumn(
        paddingValues = paddingValues,
        title = "Challenge Board",
        subtitle = "Open invitations from nearby teams",
        onBack = onBack
    ) {
        PrimaryButton("Post new challenge", onClick = onPost)
        SectionLabel("Open invitations")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(challenges, key = { it.id }) { challenge ->
                InfoCard(accented = challenge.status == ChallengeStatus.OPEN) {
                    Text(challenge.sport.uppercase(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
                    Text("${challenge.challengerTeamName}, ${challenge.challengerVillage}", color = MutedText)
                    Text("TARGET DATE: ${challenge.targetDate}", color = MutedText)
                    Text("STATUS: ${challenge.status.name}", color = MutedText)
                    if (challenge.status == ChallengeStatus.OPEN) {
                        SecondaryButton("Reply to challenge") {
                            onOpenChallenge(challenge.id)
                        }
                    } else {
                        Text("Accepted by ${challenge.acceptedByTeamName ?: "another team"}")
                    }
                }
            }
        }
    }
}
