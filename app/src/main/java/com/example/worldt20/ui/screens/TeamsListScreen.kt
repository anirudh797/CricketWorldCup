package com.example.worldt20.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.worldt20.ui.models.TeamUiModel
import com.example.worldt20.ui.viewmodel.TeamsListViewModel
import androidx.compose.ui.tooling.preview.Preview

val TeamUiModelSaver = listSaver<TeamUiModel, Any>(
    save = { listOf(it.id, it.name, it.flagUrl) },
    restore = {
        TeamUiModel(
            id = it[0] as Int,
            name = it[1] as String,
            flagUrl = it[2] as String
        )
    }
)

val NullableTeamUiModelSaver = Saver<TeamUiModel?, List<Any>>(
    save = { it?.let { listOf(it.id, it.name, it.flagUrl) } ?: emptyList() },
    restore = {
        if (it.size == 3) {
            TeamUiModel(
                id = it[0] as Int,
                name = it[1] as String,
                flagUrl = it[2] as String
            )
        } else null
    }
)

val NullableTeamUiModelPairSaver = Saver<Pair<TeamUiModel?, TeamUiModel?>, Any>(
    save = {
        listOf(
            it.first?.let { listOf(it.id, it.name, it.flagUrl) } ?: emptyList(),
            it.second?.let { listOf(it.id, it.name, it.flagUrl) } ?: emptyList()
        )
    },
    restore = {
        val first = if ((it as List<*>)[0] is List<*> && (it[0] as List<*>).size == 3) {
            val l = it[0] as List<*>
            TeamUiModel(l[0] as Int, l[1] as String, l[2] as String)
        } else null
        val second = if (it[1] is List<*> && (it[1] as List<*>).size == 3) {
            val l = it[1] as List<*>
            TeamUiModel(l[0] as Int, l[1] as String, l[2] as String)
        } else null
        Pair(first, second)
    }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamsListScreen(
    teams: List<TeamUiModel>,
    isLoading: Boolean,
    errorMessage: String,
    onTeamSelected: (TeamUiModel, TeamUiModel) -> Unit
) {
    val selectedTeams = rememberSaveable(stateSaver = NullableTeamUiModelPairSaver) { mutableStateOf(Pair<TeamUiModel?, TeamUiModel?>(null, null)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Select Teams",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            modifier = Modifier.fillMaxWidth(),
        )

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            errorMessage.isNotEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 16.sp
                    )
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(teams) { team ->
                        TeamCard(
                            team = team,
                            isSelected = team == selectedTeams.value.first || team == selectedTeams.value.second,
                            onSelect = {
                                val (team1, team2) = selectedTeams.value
                                when {
                                    team1 == null -> selectedTeams.value = Pair(team, team2)
                                    team2 == null && team1 != team -> {
                                        selectedTeams.value = Pair(team1, team)
                                        onTeamSelected(team1, team)
                                    }
                                    else -> {
                                        selectedTeams.value = Pair(team, null)
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TeamCard(
    team: TeamUiModel,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                    else MaterialTheme.colorScheme.surface
                )
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                model = team.flagUrl,
                contentDescription = "${team.name} flag",
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(4.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = team.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            if (isSelected) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            RoundedCornerShape(50)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("✓", color = MaterialTheme.colorScheme.surface, fontSize = 14.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TeamsListScreenPreview() {
    val dummyTeams = listOf(
        TeamUiModel(1, "India", "https://flagcdn.com/w320/in.png"),
        TeamUiModel(2, "Pakistan", "https://flagcdn.com/w320/pk.png")
    )
    TeamsListScreen(
        teams = dummyTeams,
        isLoading = false,
        errorMessage = "",
        onTeamSelected = { _, _ -> }
    )
}

@Preview(showBackground = true)
@Composable
private fun TeamCardPreview() {
    TeamCard(
        team = TeamUiModel(1, "India", "https://flagcdn.com/w320/in.png"),
        isSelected = true,
        onSelect = {}
    )
}
