package com.meowmate.ui.screens.games

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GameInfo(
    val id: String,
    val icon: String,
    val title: String,
    val description: String,
    val difficulty: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesScreen(onNavigateToGame: (String) -> Unit, onBack: () -> Unit) {
    val games = listOf(
        GameInfo(
            id = "laser",
            icon = "🔴",
            title = "Laser Pointer",
            description = "Move the laser dot for your cat to chase!",
            difficulty = "Easy"
        ),
        GameInfo(
            id = "tap",
            icon = "🐟",
            title = "Cat Tap",
            description = "Tap falling fish before they disappear!",
            difficulty = "Medium"
        ),
        GameInfo(
            id = "memory",
            icon = "🎴",
            title = "Memory Match",
            description = "Flip cat cards and find matching pairs!",
            difficulty = "Hard"
        ),
        GameInfo(
            id = "feather",
            icon = "🪶",
            title = "Feather String",
            description = "Swipe to play with a feather!",
            difficulty = "Easy"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🎮 Cat Games") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(games) { game ->
                GameCard(
                    game = game,
                    onClick = { onNavigateToGame(game.id) }
                )
            }
        }
    }
}

@Composable
fun GameCard(game: GameInfo, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(game.icon, fontSize = 40.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = game.title,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = game.description,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                lineHeight = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            AssistChip(
                onClick = {},
                label = { Text(game.difficulty, fontSize = 11.sp) }
            )
        }
    }
}
