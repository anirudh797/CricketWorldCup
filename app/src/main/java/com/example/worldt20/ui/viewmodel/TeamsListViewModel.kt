package com.example.worldt20.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldt20.domain.models.Team
import com.example.worldt20.domain.usecases.GetTeamsUseCase
import com.example.worldt20.ui.models.TeamUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class TeamsListViewModel : ViewModel(), KoinComponent {
    private val getTeamsUseCase: GetTeamsUseCase by inject()

    private val _teams = MutableStateFlow<List<TeamUiModel>>(emptyList())
    val teams: StateFlow<List<TeamUiModel>> = _teams.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow("")
    val errorMessage: StateFlow<String> = _errorMessage.asStateFlow()

    init {
        loadTeams()
    }

    private fun loadTeams() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = ""
            val result = getTeamsUseCase()
            result.onSuccess { teams ->
                _teams.value = teams.map { it.toUiModel() }
            }
            result.onFailure { error ->
                _errorMessage.value = error.message ?: "Unknown error loading teams"
            }
            _isLoading.value = false
        }
    }

    private fun Team.toUiModel() = TeamUiModel(
        id = id,
        name = name,
        flagUrl = flag
    )
}
