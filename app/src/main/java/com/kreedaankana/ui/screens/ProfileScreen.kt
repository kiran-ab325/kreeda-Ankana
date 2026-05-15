package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import com.kreedaankana.domain.repository.LocalProfile
import com.kreedaankana.ui.theme.MutedText

@Composable
fun ProfileScreen(
    paddingValues: PaddingValues,
    profile: LocalProfile?,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    ScreenColumn(
        paddingValues = paddingValues,
        title = "Profile",
        subtitle = "Local captain identity",
        onBack = onBack
    ) {
        InfoCard(accented = true) {
            Text(
                profile?.teamName?.uppercase() ?: "NO TEAM",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black
            )
            Text("VILLAGE: ${profile?.village ?: "-"}", color = MutedText)
            Text("CAPTAIN: ${profile?.captainName ?: "-"}", color = MutedText)
        }
        PrimaryButton("Logout", onClick = onLogout)
    }
}
