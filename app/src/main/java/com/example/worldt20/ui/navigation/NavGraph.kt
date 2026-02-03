package com.example.worldt20.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.worldt20.ui.models.TeamUiModel
import com.example.worldt20.ui.screens.MatchCentreScreen
import com.example.worldt20.ui.screens.TeamsListScreen
import com.example.worldt20.ui.viewmodel.MatchViewModel
import com.example.worldt20.ui.viewmodel.TeamsListViewModel
import org.koin.androidx.compose.koinViewModel

object NavRoutes {
    const val TEAMS_LIST = "teams_list"
    const val MATCH_CENTRE = "match_centre/{team1Id}/{team1Name}/{team1Flag}/{team2Id}/{team2Name}/{team2Flag}"

    fun getMatchCentreRoute(
        team1Id: Int,
        team1Name: String,
        team1Flag: String,
        team2Id: Int,
        team2Name: String,
        team2Flag: String
    ): String = "match_centre/$team1Id/$team1Name/${Uri.encode(team1Flag)}/$team2Id/$team2Name/${Uri.encode(team2Flag)}"
}

@Composable
fun WorldT20NavHost(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.TEAMS_LIST
    ) {
        composable(NavRoutes.TEAMS_LIST) {
            val viewModel: TeamsListViewModel = koinViewModel()
            val teams by viewModel.teams.collectAsState()
            val isLoading by viewModel.isLoading.collectAsState()
            val errorMessage by viewModel.errorMessage.collectAsState()
            TeamsListScreen(
                teams = teams,
                isLoading = isLoading,
                errorMessage = errorMessage,
                onTeamSelected = { team1, team2 ->
                    navController.navigate(
                        NavRoutes.getMatchCentreRoute(
                            team1Id = team1.id,
                            team1Name = team1.name,
                            team1Flag = team1.flagUrl,
                            team2Id = team2.id,
                            team2Name = team2.name,
                            team2Flag = team2.flagUrl
                        )
                    )
                }
            )
        }
        composable(NavRoutes.MATCH_CENTRE) { backStackEntry ->
            val viewModel: MatchViewModel = koinViewModel<MatchViewModel>()
            val team1Id = backStackEntry.arguments?.getInt("team1Id") ?: 1
            val team1Name = backStackEntry.arguments?.getString("team1Name") ?: ""
            val team1Flag = Uri.decode(backStackEntry.arguments?.getString("team1Flag") ?: "")
            val team2Id = backStackEntry.arguments?.getInt("team2Id") ?: 2
            val team2Name = backStackEntry.arguments?.getString("team2Name") ?: ""
            val team2Flag = Uri.decode(backStackEntry.arguments?.getString("team2Flag") ?: "")
            val team1 = TeamUiModel(team1Id, team1Name, team1Flag)
            val team2 = TeamUiModel(team2Id, team2Name, team2Flag)
            MatchCentreScreen(
                viewModel = viewModel,
                team1 = team1,
                team2 = team2,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
