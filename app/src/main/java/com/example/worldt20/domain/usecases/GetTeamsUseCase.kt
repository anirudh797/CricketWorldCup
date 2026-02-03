package com.example.worldt20.domain.usecases
import com.example.worldt20.domain.models.Team
import com.example.worldt20.data.repository.TeamsRepository

class GetTeamsUseCase(private val teamsRepository: TeamsRepository) {
    operator fun invoke(): Result<List<Team>> = teamsRepository.getTeams()
}