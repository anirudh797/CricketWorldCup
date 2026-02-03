package com.example.worldt20.domain.usecases

import com.example.worldt20.domain.models.BallOutcome
import com.example.worldt20.domain.models.Innings
import kotlin.random.Random

class SimulateBallUseCase {
    /**
     * Simulates a single ball and returns the outcome with updated innings
     *
     * Probability Distribution:
     * - Dot (0): 25%
     * - Single (1): 28%
     * - Double (2): 15%
     * - Triple (3): 8%
     * - Boundary (4): 12%
     * - Six (6): 4%
     * - Wicket: 6%
     * - Wide: 1%
     * - NoBall: 1%
     */
    operator fun invoke(innings: Innings): Pair<BallOutcome, Innings> {
        val random = Random.nextDouble(0.0, 100.0)

        return when {
            random < 25.0 -> {
                // Dot ball
                BallOutcome.DotBall to innings.copy(legalBalls = innings.legalBalls + 1, balls = innings.balls + 1)
            }
            random < 53.0 -> {
                // Single (1 run)
                BallOutcome.Runs(1) to innings.copy(
                    runs = innings.runs + 1,
                    legalBalls = innings.legalBalls + 1,
                    balls = innings.balls + 1
                )
            }
            random < 68.0 -> {
                // Double (2 runs)
                BallOutcome.Runs(2) to innings.copy(
                    runs = innings.runs + 2,
                    legalBalls = innings.legalBalls + 1,
                    balls = innings.balls + 1
                )
            }
            random < 76.0 -> {
                // Triple (3 runs)
                BallOutcome.Runs(3) to innings.copy(
                    runs = innings.runs + 3,
                    legalBalls = innings.legalBalls + 1,
                    balls = innings.balls + 1
                )
            }
            random < 88.0 -> {
                // Boundary (4 runs)
                BallOutcome.Runs(4) to innings.copy(
                    runs = innings.runs + 4,
                    legalBalls = innings.legalBalls + 1,
                    balls = innings.balls + 1
                )
            }
            random < 92.0 -> {
                // Six (6 runs)
                BallOutcome.Runs(6) to innings.copy(
                    runs = innings.runs + 6,
                    legalBalls = innings.legalBalls + 1,
                    balls = innings.balls + 1
                )
            }
            random < 98.0 -> {
                // Wicket
                BallOutcome.Wicket to innings.copy(
                    wickets = innings.wickets + 1,
                    legalBalls = innings.legalBalls + 1,
                    balls = innings.balls + 1
                )
            }
            random < 99.0 -> {
                // Wide (1 extra run, 1 extra ball)
                BallOutcome.Wide to innings.copy(
                    runs = innings.runs + 1,
                    balls = innings.balls + 1
                )
            }
            else -> {
                // No ball (1 extra run, 1 extra ball, batter cannot be out)
                BallOutcome.NoBall to innings.copy(
                    runs = innings.runs + 1,
                    balls = innings.balls + 1
                )
            }
        }
    }
}

