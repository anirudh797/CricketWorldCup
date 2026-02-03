package com.example.worldt20.domain.usecases

import com.example.worldt20.domain.models.Match
import com.example.worldt20.domain.models.Team

class DetermineWinnerUseCase {
    operator fun invoke(match: Match): Pair<Boolean, Team?> {
        // If match is already over
        if (match.isMatchOver) {
            return Pair(true, match.winner)
        }

        // First innings is over, start second innings
        if (match.currentInnings == 1 && match.innings1.isInningsOver) {
            return Pair(false, null) // Match not over, proceed to second innings
        }

        // Both innings are over
        if (match.currentInnings == 2 && match.innings2?.isInningsOver == true) {
            val innings1Runs = match.innings1.runs
            val innings2Runs = match.innings2.runs

            return if (innings2Runs > innings1Runs) {
                Pair(true, match.team2)
            } else {
                Pair(true, match.team1)
            }
        }

        // Check if team 2 has already won (during their innings)
        if (match.currentInnings == 2 && match.innings2 != null) {
            if (match.innings2.runs > match.innings1.runs) {
                return Pair(true, match.team2)
            }
        }

        return Pair(false, null)
    }
}

