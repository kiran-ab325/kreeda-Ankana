package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import com.kreedaankana.domain.model.Challenge
import com.kreedaankana.ui.theme.MutedText

@Composable
fun ReplyChallengeScreen(
    paddingValues: PaddingValues,
    challenge: Challenge?,
    onBack: () -> Unit,
    onAccept: (String) -> Unit
) {
    var message by remember { mutableStateOf("We accept. Share final ground timing.") }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Reply",
        subtitle = "Confirm a match with both captains aware",
        onBack = onBack
    ) {
        InfoCard(accented = true) {
            Text(challenge?.sport?.uppercase() ?: "CHALLENGE", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
            Text(challenge?.challengerTeamName ?: "Unknown team", color = MutedText)
            Text("DATE: ${challenge?.targetDate ?: "-"}", color = MutedText)
        }
        KreedaTextField(
            value = message,
            onValueChange = { message = it },
            label = "Reply note",
            placeholder = "We accept",
            icon = Icons.Default.Message
        )
        PrimaryButton("Accept match") {
            onAccept(message)
        }
    }
}
