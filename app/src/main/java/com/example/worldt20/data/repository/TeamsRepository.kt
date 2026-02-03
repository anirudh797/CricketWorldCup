package com.example.worldt20.data.repository

import android.content.Context
import com.example.worldt20.data.models.TeamDto
import com.example.worldt20.domain.models.Team
import kotlinx.serialization.json.Json
import java.io.IOException

class TeamsRepository(private val context: Context) {

    private val json = Json { ignoreUnknownKeys = true }

    fun getTeams(): Result<List<Team>> = try {
        val jsonString = context.assets.open("teams.json").bufferedReader().readText()
        val teamsDto = json.decodeFromString<List<TeamDto>>(jsonString)
        Result.success(teamsDto.map { it.toDomain() })
    } catch (e: IOException) {
        Result.failure(Exception("Failed to read teams.json", e))
    } catch (e: Exception) {
        Result.failure(Exception("Failed to parse teams JSON", e))
    }

    private fun TeamDto.toDomain() = Team(
        id = id,
        name = name,
        flag = flag
    )
}

