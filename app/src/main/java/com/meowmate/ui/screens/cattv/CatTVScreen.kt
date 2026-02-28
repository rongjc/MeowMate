package com.meowmate.ui.screens.cattv

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class TVChannel(
    val id: String,
    val name: String,
    val emoji: String,
    val description: String,
    val bgColor: Color,
    val animations: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatTVScreen(onBack: () -> Unit) {
    val channels = listOf(
        TVChannel("birds", "Birds", "🐦", "Watch birds sing and flutter", Color(0xFFE3F2FD), listOf("🐦", "🦜", "🦤", "🐤")),
        TVChannel("fish", "Fish", "🐟", "Relaxing fish swimming", Color(0xFFE0F7FA), listOf("🐟", "🐠", "🦈", "🐚")),
        TVChannel("squirrels", "Squirrels", "🐿️", "Playful squirrels", Color(0xFFFFF3E0), listOf("🐿️", "🌰", "🍃", "🦶")),
        TVChannel("butterflies", "Butterflies", "🦸", "Colorful butterflies", Color(0xFFF3E5F5), listOf("🦸", "🌸", "🌺", "🌼")),
        TVChannel("bugs", "Bugs", "🐞", "Crawling bugs and insects", Color(0xFFF1F8E9), listOf("🐞", "🐜", "🐝", "🦗")),
        TVChannel("mice", "Mice", "🐭", "Scurrying mice", Color(0xFFFCE4EC), listOf("🐭", "🐭", "🦨", "🍞")),
        TVChannel("laser", "Laser Dots", "🔴", "Mysterious red dots", Color(0xFFFFEBEE), listOf("🔴", "🟠", "🟡", "🔵")),
        TVChannel("nature", "Nature Sounds", "🌿", "Peaceful nature scenes", Color(0xFFE8F5E9), listOf("🌿", "🌲", "🌾", "🌻")),
        TVChannel("fireplace", "Fireplace", "🔥", "Cozy crackling fire", Color(0xFFFFF8E1), listOf("🔥", "🪨", "💨", "✨")),
        TVChannel("aquarium", "Aquarium", "🐡", "Beautiful aquarium", Color(0xFFE0F2F1), listOf("🐡", "🐙", "🪀", "🐚"))
    )

    var selectedChannel by remember { mutableStateOf(channels[0]) }
    var isPlaying by remember { mutableStateOf(true) }
    var animIndex by remember { mutableStateOf(0) }

    // Animation ticker
    LaunchedEffect(isPlaying, selectedChannel) {
        while (isPlaying) {
            kotlinx.coroutines.delay(800)
            animIndex = (animIndex + 1) % selectedChannel.animations.size
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📺 Cat TV") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // TV Screen
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(selectedChannel.bgColor),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Animated content
                    val scale by animateFloatAsState(
                        targetValue = if (isPlaying) 1.1f else 1f,
                        animationSpec = repeatable(
                            iterations = RepeatMode.Reverse.ordinal,
                            animation = tween(500)
                        )
                    )
                    Text(
                        text = selectedChannel.animations[animIndex],
                        fontSize = (64 * scale).sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = selectedChannel.name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                    Text(
                        text = selectedChannel.description,
                        fontSize = 13.sp,
                        color = Color.DarkGray.copy(alpha = 0.7f)
                    )
                }
            }

            // Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                IconButton(
                    onClick = { isPlaying = !isPlaying },
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                ) {
                    Icon(
                        if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (isPlaying) "Pause" else "Play",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Channel list
            Text(
                text = "Channels",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(channels) { channel ->
                    Card(
                        modifier = Modifier
                            .width(90.dp)
                            .clickable { selectedChannel = channel },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (channel.id == selectedChannel.id)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surface
                        ),
                        border = if (channel.id == selectedChannel.id)
                            BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                        else null
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(channel.emoji, fontSize = 24.sp)
                            Text(
                                text = channel.name,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}
