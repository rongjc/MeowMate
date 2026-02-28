package com.meowmate.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.meowmate.ui.navigation.Screen
import com.meowmate.ui.theme.CatOrange

data class HomeFeature(
    val icon: String,
    val title: String,
    val description: String,
    val route: String,
    val gradient: List<Color>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    val features = listOf(
        HomeFeature(
            icon = "📚",
            title = "Knowledge",
            description = "Cat facts & AI chat",
            route = Screen.Knowledge.route,
            gradient = listOf(Color(0xFFFF8C42), Color(0xFFFFCA28))
        ),
        HomeFeature(
            icon = "🔊",
            title = "Sounds",
            description = "Decode cat sounds",
            route = Screen.Sounds.route,
            gradient = listOf(Color(0xFF42A5F5), Color(0xFF66BB6A))
        ),
        HomeFeature(
            icon = "💬",
            title = "Translator",
            description = "What is my cat saying?",
            route = Screen.Translator.route,
            gradient = listOf(Color(0xFF9C6FDE), Color(0xFFFFB3C6))
        ),
        HomeFeature(
            icon = "🎮",
            title = "Games",
            description = "Play with your cat",
            route = Screen.Games.route,
            gradient = listOf(Color(0xFF66BB6A), Color(0xFF42A5F5))
        ),
        HomeFeature(
            icon = "📺",
            title = "Cat TV",
            description = "Videos for cats",
            route = Screen.CatTV.route,
            gradient = listOf(Color(0xFFFFB3C6), Color(0xFF9C6FDE))
        ),
        HomeFeature(
            icon = "⚙️",
            title = "Settings",
            description = "Customize your app",
            route = Screen.Settings.route,
            gradient = listOf(Color(0xFF9E9E9E), Color(0xFF8B5E3C))
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🐱",
                            fontSize = 28.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "MeowMate",
                                fontWeight = FontWeight.Bold,
                                fontSize = 22.sp
                            )
                            Text(
                                text = "Your cat companion",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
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
            items(features) { feature ->
                FeatureCard(
                    feature = feature,
                    onClick = { onNavigate(feature.route) }
                )
            }
        }
    }
}

@Composable
fun FeatureCard(feature: HomeFeature, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(colors = feature.gradient)
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = feature.icon,
                        fontSize = 28.sp
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = feature.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = feature.description,
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.85f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        }
    }
}
