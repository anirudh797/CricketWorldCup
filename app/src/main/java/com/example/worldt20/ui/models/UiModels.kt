package com.example.worldt20.ui.models

data class TeamUiModel(
    val id: Int,
    val name: String,
    val flagUrl: String
)

data class MatchUiState(
    val team1: TeamUiModel,
    val team2: TeamUiModel,
    val team1Score: Int = 0,
    val team1Wickets: Int = 0,
    val team1Overs: String = "0.0",
    val team2Score: Int = 0,
    val team2Wickets: Int = 0,
    val team2Overs: String = "0.0",
    val currentInnings: Int = 1,
    val lastBallOutcome: String = "",
    val isMatchOver: Boolean = false,
    val winner: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)

