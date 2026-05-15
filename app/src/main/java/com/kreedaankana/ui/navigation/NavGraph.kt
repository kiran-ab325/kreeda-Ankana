package com.kreedaankana.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdsClick
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsKabaddi
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kreedaankana.ui.KreedaViewModel
import com.kreedaankana.ui.screens.AuthScreen
import com.kreedaankana.ui.screens.BookSlotScreen
import com.kreedaankana.ui.screens.ChallengeBoardScreen
import com.kreedaankana.ui.screens.DashboardScreen
import com.kreedaankana.ui.screens.GroundCalendarScreen
import com.kreedaankana.ui.screens.GroundSelectionScreen
import com.kreedaankana.ui.screens.PostChallengeScreen
import com.kreedaankana.ui.screens.ProfileScreen
import com.kreedaankana.ui.screens.ReplyChallengeScreen
import com.kreedaankana.ui.screens.ScoreWallScreen
import com.kreedaankana.ui.screens.TeamManagementScreen
import com.kreedaankana.ui.theme.ElectricLime
import com.kreedaankana.ui.theme.Night
import com.kreedaankana.ui.theme.Outline
import com.kreedaankana.ui.theme.Panel

object Routes {
    const val Auth = "auth"
    const val Dashboard = "dashboard"
    const val GroundSelection = "grounds"
    const val GroundCalendar = "groundCalendar/{groundId}"
    const val BookSlot = "bookSlot/{groundId}/{hour}"
    const val ChallengeBoard = "challengeBoard"
    const val PostChallenge = "postChallenge"
    const val ReplyChallenge = "replyChallenge/{challengeId}"
    const val ScoreWall = "scoreWall"
    const val TeamManagement = "teamManagement"
    const val Profile = "profile"

    fun groundCalendar(groundId: String) = "groundCalendar/$groundId"
    fun bookSlot(groundId: String, hour: Int) = "bookSlot/$groundId/$hour"
    fun replyChallenge(challengeId: String) = "replyChallenge/$challengeId"
}

@Composable
fun KreedaNavGraph(
    viewModel: KreedaViewModel,
    snackbarHost: @Composable () -> Unit,
    showSnackbar: @Composable (String) -> Unit
) {
    val navController = rememberNavController()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val showChrome = currentRoute != Routes.Auth

    uiState.snackbarMessage?.let { showSnackbar(it) }

    LaunchedEffect(uiState.profile) {
        if (uiState.profile != null) {
            navController.navigate(Routes.Dashboard) {
                popUpTo(Routes.Auth) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    Scaffold(
        snackbarHost = snackbarHost,
        containerColor = Color(0xFF111508),
        topBar = {
            if (showChrome) {
                KreedaTopBar()
            }
        },
        bottomBar = {
            if (showChrome) {
                KreedaBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Routes.Dashboard) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Routes.Auth
        ) {
            composable(Routes.Auth) {
                AuthScreen(
                    paddingValues = paddingValues,
                    onSignIn = viewModel::signIn
                )
            }
            composable(Routes.Dashboard) {
                DashboardScreen(
                    paddingValues = paddingValues,
                    uiState = uiState,
                    onBookGround = { navController.navigate(Routes.GroundSelection) },
                    onPostChallenge = { navController.navigate(Routes.PostChallenge) },
                    onChallengeBoard = { navController.navigate(Routes.ChallengeBoard) },
                    onScoreWall = { navController.navigate(Routes.ScoreWall) },
                    onTeams = { navController.navigate(Routes.TeamManagement) },
                    onProfile = { navController.navigate(Routes.Profile) }
                )
            }
            composable(Routes.GroundSelection) {
                GroundSelectionScreen(
                    paddingValues = paddingValues,
                    grounds = uiState.grounds,
                    onBack = navController::popBackStack,
                    onGroundSelected = { navController.navigate(Routes.groundCalendar(it)) }
                )
            }
            composable(
                route = Routes.GroundCalendar,
                arguments = listOf(navArgument("groundId") { type = NavType.StringType })
            ) { entry ->
                val groundId = entry.arguments?.getString("groundId").orEmpty()
                GroundCalendarScreen(
                    paddingValues = paddingValues,
                    ground = uiState.grounds.firstOrNull { it.id == groundId },
                    bookings = uiState.bookings,
                    today = uiState.today,
                    onBack = navController::popBackStack,
                    onSlotSelected = { hour -> navController.navigate(Routes.bookSlot(groundId, hour)) }
                )
            }
            composable(
                route = Routes.BookSlot,
                arguments = listOf(
                    navArgument("groundId") { type = NavType.StringType },
                    navArgument("hour") { type = NavType.IntType }
                )
            ) { entry ->
                val groundId = entry.arguments?.getString("groundId").orEmpty()
                val hour = entry.arguments?.getInt("hour") ?: 0
                BookSlotScreen(
                    paddingValues = paddingValues,
                    ground = uiState.grounds.firstOrNull { it.id == groundId },
                    hour = hour,
                    teams = uiState.teams,
                    onBack = navController::popBackStack,
                    onBook = { sport ->
                        viewModel.bookSlot(groundId, hour, sport)
                        navController.navigate(Routes.Dashboard) {
                            popUpTo(Routes.GroundSelection) { inclusive = true }
                        }
                    }
                )
            }
            composable(Routes.ChallengeBoard) {
                ChallengeBoardScreen(
                    paddingValues = paddingValues,
                    challenges = uiState.challenges,
                    onBack = navController::popBackStack,
                    onPost = { navController.navigate(Routes.PostChallenge) },
                    onOpenChallenge = { navController.navigate(Routes.replyChallenge(it)) }
                )
            }
            composable(Routes.PostChallenge) {
                PostChallengeScreen(
                    paddingValues = paddingValues,
                    today = uiState.today,
                    onBack = navController::popBackStack,
                    onPost = { sport, date ->
                        viewModel.postChallenge(sport, date)
                        navController.popBackStack()
                    }
                )
            }
            composable(
                route = Routes.ReplyChallenge,
                arguments = listOf(navArgument("challengeId") { type = NavType.StringType })
            ) { entry ->
                val challengeId = entry.arguments?.getString("challengeId").orEmpty()
                ReplyChallengeScreen(
                    paddingValues = paddingValues,
                    challenge = uiState.challenges.firstOrNull { it.id == challengeId },
                    onBack = navController::popBackStack,
                    onAccept = { message ->
                        viewModel.acceptChallenge(challengeId, message)
                        navController.popBackStack()
                    }
                )
            }
            composable(Routes.ScoreWall) {
                ScoreWallScreen(
                    paddingValues = paddingValues,
                    scores = uiState.scores,
                    onBack = navController::popBackStack,
                    onAddResult = viewModel::addResult
                )
            }
            composable(Routes.TeamManagement) {
                TeamManagementScreen(
                    paddingValues = paddingValues,
                    teams = uiState.teams,
                    onBack = navController::popBackStack,
                    onSaveTeam = viewModel::saveTeam
                )
            }
            composable(Routes.Profile) {
                ProfileScreen(
                    paddingValues = paddingValues,
                    profile = uiState.profile,
                    onBack = navController::popBackStack,
                    onLogout = {
                        viewModel.logout()
                        navController.navigate(Routes.Auth) {
                            popUpTo(Routes.Dashboard) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun KreedaTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Night)
            .statusBarsPadding()
            .border(1.dp, Outline)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            Icons.Default.SportsKabaddi,
            contentDescription = null,
            tint = ElectricLime,
            modifier = Modifier.size(34.dp)
        )
        Text(
            text = "KREEDA-ANKANA",
            color = ElectricLime,
            fontWeight = FontWeight.Black,
            modifier = Modifier.weight(1f)
        )
        Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color(0xFF9698A1))
    }
}

@Composable
private fun KreedaBottomBar(currentRoute: String?, onNavigate: (String) -> Unit) {
    val items = listOf(
        BottomItem("Home", Routes.Dashboard, Icons.Default.GridView),
        BottomItem("Challenges", Routes.ChallengeBoard, Icons.Default.AdsClick),
        BottomItem("Scores", Routes.ScoreWall, Icons.Default.EmojiEvents),
        BottomItem("Teams", Routes.TeamManagement, Icons.Default.Groups),
        BottomItem("Profile", Routes.Profile, Icons.Default.Person)
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Night)
            .border(1.dp, Outline)
            .navigationBarsPadding()
            .padding(horizontal = 8.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            Column(
                modifier = Modifier
                    .background(if (selected) Panel else Color.Transparent, RoundedCornerShape(4.dp))
                    .clickable { onNavigate(item.route) }
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    item.icon,
                    contentDescription = item.label,
                    tint = if (selected) ElectricLime else Color(0xFF8A8B94),
                    modifier = Modifier.size(25.dp)
                )
                Text(
                    item.label.uppercase(),
                    color = if (selected) ElectricLime else Color(0xFF8A8B94),
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}

private data class BottomItem(
    val label: String,
    val route: String,
    val icon: ImageVector
)
