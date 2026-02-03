package com.example.worldt20.domain.models

data class Match(
    val team1: Team,
    val team2: Team,
    val innings1: Innings = Innings(team1.name),
    val innings2: Innings? = null,
    val isMatchOver: Boolean = false,
    val winner: Team? = null,
    val currentInnings: Int = 1 // 1 or 2
)

data class Innings(
    val teamName: String,
    val runs: Int = 0,
    val wickets: Int = 0,
    val balls: Int = 0, // Total balls played (including extras)
    val legalBalls: Int = 0 // Only counts regular balls (not extras)
) {
    val overs: Float
        get() = legalBalls / 6f

    val oversDisplay: String
        get() {
            val completedOvers = legalBalls / 6
            val balls = legalBalls % 6
            return "$completedOvers.$balls"
        }

    val isInningsOver: Boolean
        get() = legalBalls >= 12 || wickets >= 3
}

