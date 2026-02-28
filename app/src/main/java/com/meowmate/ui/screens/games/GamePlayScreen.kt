package com.meowmate.ui.screens.games

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamePlayScreen(gameId: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (gameId) {
                            "laser" -> "🔴 Laser Pointer"
                            "tap" -> "🐟 Cat Tap"
                            "memory" -> "🎴 Memory Match"
                            "feather" -> "🪶 Feather String"
                            else -> "Game"
                        }
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (gameId) {
                "laser" -> LaserPointerGame()
                "tap" -> CatTapGame()
                "memory" -> MemoryMatchGame()
                "feather" -> FeatherStringGame()
                else -> Text("Unknown game")
            }
        }
    }
}

@Composable
fun LaserPointerGame() {
    var laserPosition by remember { mutableStateOf(Offset(200f, 400f)) }
    var catReaction by remember { mutableStateOf("🐱") }
    val reactions = listOf("🐱", "😼", "🙀", "😺", "😹")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .pointerInput(Unit) {
                detectDragGestures { _, dragAmount ->
                    laserPosition = Offset(
                        x = (laserPosition.x + dragAmount.x).coerceIn(0f, size.width.toFloat()),
                        y = (laserPosition.y + dragAmount.y).coerceIn(0f, size.height.toFloat())
                    )
                    catReaction = reactions.random()
                }
            }
    ) {
        // Laser dot
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        laserPosition.x.roundToInt() - 15,
                        laserPosition.y.roundToInt() - 15
                    )
                }
                .size(30.dp)
                .clip(CircleShape)
                .background(Color.Red)
        )

        // Glow effect
        Box(
            modifier = Modifier
                .offset {
                    IntOffset(
                        laserPosition.x.roundToInt() - 25,
                        laserPosition.y.roundToInt() - 25
                    )
                }
                .size(50.dp)
                .clip(CircleShape)
                .background(Color.Red.copy(alpha = 0.3f))
        )

        // Cat reaction
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
        ) {
            Text(catReaction, fontSize = 64.sp)
        }

        // Instructions
        Text(
            text = "Drag to move the laser",
            color = Color.White.copy(alpha = 0.5f),
            fontSize = 14.sp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        )
    }
}

@Composable
fun CatTapGame() {
    var score by remember { mutableStateOf(0) }
    var timeLeft by remember { mutableStateOf(60) }
    var fishList by remember { mutableStateOf(listOf<Pair<String, Offset>>()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        // Timer
        scope.launch {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
        }
        // Spawn fish
        scope.launch {
            while (timeLeft > 0) {
                val x = Random.nextFloat() * 0.8f + 0.1f
                val y = Random.nextFloat() * 0.7f + 0.1f
                val emoji = listOf("🐟", "🐠", "🦐", "🐢").random()
                val id = System.currentTimeMillis().toString()
                fishList = fishList + (id to Offset(x, y))
                delay(800)
                // Remove after 2 seconds if not tapped
                scope.launch {
                    delay(2000)
                    fishList = fishList.filter { it.first != id }
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF001B4E))
    ) {
        // Fish
        fishList.forEach { (id, relPos) ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(id) {
                        detectTapGestures {
                            if (it.x / size.width in (relPos.x - 0.07f)..(relPos.x + 0.07f) &&
                                it.y / size.height in (relPos.y - 0.07f)..(relPos.y + 0.07f)) {
                                score++
                                fishList = fishList.filter { f -> f.first != id }
                            }
                        }
                    }
            ) {
                Text(
                    text = id.let { fishList.firstOrNull { f -> f.first == id }?.first?.let { fishList.firstOrNull { f -> f.first == it }?.second?.let { "" } } } ?: "🐟",
                    fontSize = 36.sp,
                    modifier = Modifier
                        .fillMaxSize()
                        .wrapContentSize(Alignment.TopStart)
                        .padding(
                            start = (relPos.x * 300).dp,
                            top = (relPos.y * 500).dp
                        )
                )
            }
        }

        // Score and timer
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Score: $score",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Time: ${timeLeft}s",
                color = if (timeLeft <= 10) Color.Red else Color.White,
                fontSize = 18.sp
            )
        }

        if (timeLeft == 0) {
            Card(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(32.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🏆 Game Over!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Final Score: $score", fontSize = 18.sp)
                }
            }
        }
    }
}

@Composable
fun MemoryMatchGame() {
    val catEmojis = listOf("🐱", "😺", "😻", "😼", "😽", "😾", "🙀", "😹")
    val cards = remember { (catEmojis + catEmojis).shuffled() }
    var flippedIndices by remember { mutableStateOf(setOf<Int>()) }
    var matchedIndices by remember { mutableStateOf(setOf<Int>()) }
    var isChecking by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Matched: ${matchedIndices.size / 2}/${catEmojis.size}",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (matchedIndices.size == cards.size) {
            Text("🎉 You Won! All pairs matched!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        // 4x4 grid
        val rows = cards.chunked(4)
        rows.forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                row.forEachIndexed { colIndex, emoji ->
                    val index = rows.indexOf(row) * 4 + colIndex
                    val isFlipped = index in flippedIndices || index in matchedIndices
                    Card(
                        modifier = Modifier
                            .size(72.dp)
                            .clickable(
                                enabled = !isChecking && index !in matchedIndices && flippedIndices.size < 2
                            ) {
                                flippedIndices = flippedIndices + index
                                if (flippedIndices.size == 2) {
                                    isChecking = true
                                    val indices = flippedIndices.toList()
                                    scope.launch {
                                        delay(700)
                                        if (cards[indices[0]] == cards[indices[1]]) {
                                            matchedIndices = matchedIndices + indices[0] + indices[1]
                                        }
                                        flippedIndices = emptySet()
                                        isChecking = false
                                    }
                                }
                            },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isFlipped) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Text(
                                text = if (isFlipped) emoji else "🐾",
                                fontSize = 28.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FeatherStringGame() {
    var featherPos by remember { mutableStateOf(Offset(200f, 300f)) }
    var stringPoints by remember { mutableStateOf(listOf<Offset>()) }
    var catMood by remember { mutableStateOf("🐱") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8E7))
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        featherPos = offset
                        stringPoints = listOf(offset)
                        catMood = listOf("😺", "🙀", "😻").random()
                    },
                    onDrag = { change, _ ->
                        featherPos = change.position
                        stringPoints = (stringPoints + change.position).takeLast(20)
                    }
                )
            }
    ) {
        // Draw string trail using Canvas
        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
            for (i in 1 until stringPoints.size) {
                drawLine(
                    color = Color(0xFF8B5E3C),
                    start = stringPoints[i - 1],
                    end = stringPoints[i],
                    strokeWidth = 3f
                )
            }
        }

        // Feather
        if (stringPoints.isNotEmpty()) {
            Text(
                text = "🪶",
                fontSize = 32.sp,
                modifier = Modifier.offset {
                    IntOffset(
                        featherPos.x.roundToInt() - 20,
                        featherPos.y.roundToInt() - 20
                    )
                }
            )
        }

        // Cat
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        ) {
            Text(catMood, fontSize = 56.sp)
        }

        Text(
            text = "Drag to play with the feather!",
            color = Color(0xFF8B5E3C).copy(alpha = 0.6f),
            fontSize = 14.sp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        )
    }
}
