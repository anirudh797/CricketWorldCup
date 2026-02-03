package com.example.worldt20.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldt20.domain.models.BallOutcome
import com.example.worldt20.domain.models.Innings
import com.example.worldt20.domain.models.Match
import com.example.worldt20.domain.models.Team
import com.example.worldt20.domain.usecases.DetermineWinnerUseCase
import com.example.worldt20.domain.usecases.SimulateBallUseCase
import com.example.worldt20.ui.models.MatchUiState
import com.example.worldt20.ui.models.TeamUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class MatchViewModel : ViewModel(), KoinComponent {
    private val simulateBallUseCase: SimulateBallUseCase by inject()
    private val determineWinnerUseCase: DetermineWinnerUseCase by inject()

    private val _matchState = MutableStateFlow<MatchUiState?>(null)
    val matchState: StateFlow<MatchUiState?> = _matchState.asStateFlow()

    private var currentMatch: Match? = null

    fun initializeMatch(team1: TeamUiModel, team2: TeamUiModel) {
        val domainTeam1 = Team(
            id = team1.id,
            name = team1.name,
            flag = team1.flagUrl
        )
        val domainTeam2 = Team(
            id = team2.id,
            name = team2.name,
            flag = team2.flagUrl
        )

        currentMatch = Match(
            team1 = domainTeam1,
            team2 = domainTeam2,
            innings1 = Innings(domainTeam1.name)
        )

        _matchState.value = MatchUiState(
            team1 = team1,
            team2 = team2,
            team1Score = 0,
            team1Wickets = 0,
            team1Overs = "0.0",
            team2Score = 0,
            team2Wickets = 0,
            team2Overs = "0.0",
            currentInnings = 1,
            lastBallOutcome = "",
            isMatchOver = false,
            winner = ""
        )
    }

    fun playNextBall() {
        val match = currentMatch ?: return
        val uiState = _matchState.value ?: return

        viewModelScope.launch {
            val currentInnings = when (match.currentInnings) {
                1 -> match.innings1
                2 -> match.innings2 ?: return@launch
                else -> return@launch
            }

            val (outcome, updatedInnings) = simulateBallUseCase(currentInnings)
            val outcomeText = formatOutcome(outcome)

            // Update match based on innings
            var updatedMatch = if (match.currentInnings == 1) {
                match.copy(innings1 = updatedInnings)
            } else {
                match.copy(innings2 = updatedInnings)
            }

            // Check if innings is over
            val isInningsOver = updatedInnings.isInningsOver
            if (isInningsOver && match.currentInnings == 1) {
                // Transition to second innings
                updatedMatch = updatedMatch.copy(
                    currentInnings = 2,
                    innings2 = Innings(match.team2.name)
                )
            }

            // Check for match over
            val (isMatchOver, winner) = determineWinnerUseCase(updatedMatch)
            if (isMatchOver && winner != null) {
                updatedMatch = updatedMatch.copy(
                    isMatchOver = true,
                    winner = winner
                )
            }

            currentMatch = updatedMatch
            updateUiState(outcomeText)
        }
    }

    private fun updateUiState(lastOutcome: String = "") {
        val match = currentMatch ?: return
        val uiState = _matchState.value ?: return

        val innings1 = match.innings1
        val innings2 = match.innings2

        _matchState.value = uiState.copy(
            team1Score = innings1.runs,
            team1Wickets = innings1.wickets,
            team1Overs = innings1.oversDisplay,
            team2Score = innings2?.runs ?: 0,
            team2Wickets = innings2?.wickets ?: 0,
            team2Overs = innings2?.oversDisplay ?: "0.0",
            currentInnings = match.currentInnings,
            lastBallOutcome = lastOutcome,
            isMatchOver = match.isMatchOver,
            winner = match.winner?.name ?: ""
        )
    }

    private fun formatOutcome(outcome: BallOutcome): String {
        return when (outcome) {
            is BallOutcome.Runs -> {
                if (outcome.isExtra) {
                    "${outcome.runs} (extra)"
                } else {
                    outcome.runs.toString()
                }
            }
            BallOutcome.Wicket -> "Wicket!"
            BallOutcome.Wide -> "Wide"
            BallOutcome.NoBall -> "No Ball"
            BallOutcome.DotBall -> "Dot"
        }
    }
}
