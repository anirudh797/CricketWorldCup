package com.example.worldt20.domain.models

sealed class BallOutcome {
    data class Runs(val runs: Int, val isExtra: Boolean = false) : BallOutcome()
    object Wicket : BallOutcome()
    object Wide : BallOutcome()
    object NoBall : BallOutcome()
    object DotBall : BallOutcome()
}

