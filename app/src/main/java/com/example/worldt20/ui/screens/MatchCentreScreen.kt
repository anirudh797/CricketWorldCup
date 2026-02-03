package com.example.worldt20.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.worldt20.ui.models.TeamUiModel
import com.example.worldt20.ui.viewmodel.MatchViewModel

@Composable
fun MatchCentreScreen(
    viewModel: MatchViewModel,
    team1: TeamUiModel,
    team2: TeamUiModel,
    onBack: () -> Unit
) {
    LaunchedEffect(team1.id, team2.id) {
        viewModel.initializeMatch(team1, team2)
    }
    val matchState = viewModel.matchState.collectAsState().value ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Back button and title
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onBack,
                colors = ButtonDefaults.textButtonColors()
            ) {
                Text("← Back", color = MaterialTheme.colorScheme.primary)
            }
            Text(
                text = "Match Centre",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
        }

        // Team 1 (Bowling)
        TeamScoreCard(
            teamName = "${matchState.team1.name} (Bowling)",
            score = matchState.team1Score,
            wickets = matchState.team1Wickets,
            overs = matchState.team1Overs,
            flagUrl = matchState.team1.flagUrl
        )

        // Team 2 (Batting / Bowling based on innings)
        TeamScoreCard(
            teamName = "${matchState.team2.name} (${if (matchState.currentInnings == 1) "Batting" else "Bowling"})",
            score = matchState.team2Score,
            wickets = matchState.team2Wickets,
            overs = matchState.team2Overs,
            flagUrl = matchState.team2.flagUrl
        )

        // Match Display Area
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(16.dp)
                .background(Color.LightGray, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (matchState.isMatchOver) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "${matchState.winner} Wins!",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Score: ${matchState.team1Score} vs ${matchState.team2Score}",
                        fontSize = 16.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            } else {
                Text(
                    text = matchState.lastBallOutcome.ifEmpty { "Ready to play" },
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Button
        Button(
            onClick = { viewModel.playNextBall() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clip(RoundedCornerShape(8.dp)),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
            enabled = !matchState.isMatchOver
        ) {
            Text(
                text = if (matchState.isMatchOver) "Match Over" else "Play Next Ball",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 12.dp)
            )
        }
    }
}

@Composable
private fun TeamScoreCard(
    teamName: String,
    score: Int,
    wickets: Int,
    overs: String,
    flagUrl: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AsyncImage(
                model = flagUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(4.dp)),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = teamName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "Score: $score/$wickets",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            Text(
                text = "Overs: $overs",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
