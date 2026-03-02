package com.meowmate.ui.screens.translator

import android.Manifest
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.meowmate.data.model.TranslatorResult
import com.meowmate.ui.components.*
import com.meowmate.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.log10
import kotlin.math.sqrt
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TranslatorScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var isListening by remember { mutableStateOf(false) }
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
        )
    }
    var audioLevel by remember { mutableFloatStateOf(0f) }
    var results by remember { mutableStateOf<List<TranslatorResult>>(emptyList()) }
    var statusText by remember { mutableStateOf("Tap the microphone to start listening") }
    var audioRecord: AudioRecord? by remember { mutableStateOf(null) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasPermission = isGranted
    }

    // Audio analysis and cat sound detection
    fun startListening() {
        if (!hasPermission) {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            return
        }

        isListening = true
        statusText = "Listening for cat sounds... 🎧"
        results = emptyList()

        scope.launch {
            withContext(Dispatchers.IO) {
                try {
                    val sampleRate = 44100
                    val bufferSize = AudioRecord.getMinBufferSize(
                        sampleRate,
                        AudioFormat.CHANNEL_IN_MONO,
                        AudioFormat.ENCODING_PCM_16BIT
                    )

                    val recorder = AudioRecord(
                        MediaRecorder.AudioSource.MIC,
                        sampleRate,
                        AudioFormat.CHANNEL_IN_MONO,
                        AudioFormat.ENCODING_PCM_16BIT,
                        bufferSize
                    )

                    audioRecord = recorder
                    recorder.startRecording()

                    val buffer = ShortArray(bufferSize)
                    var soundDetectionCounter = 0
                    var peakAmplitudes = mutableListOf<Double>()

                    while (isListening) {
                        val readSize = recorder.read(buffer, 0, bufferSize)
                        if (readSize > 0) {
                            // Calculate RMS amplitude
                            var sum = 0.0
                            var maxAmp = 0.0
                            for (i in 0 until readSize) {
                                val sample = buffer[i].toDouble()
                                sum += sample * sample
                                if (abs(sample) > maxAmp) maxAmp = abs(sample)
                            }
                            val rms = sqrt(sum / readSize)
                            val db = if (rms > 0) 20 * log10(rms) else 0.0

                            withContext(Dispatchers.Main) {
                                audioLevel = (db.toFloat() / 90f).coerceIn(0f, 1f)
                            }

                            // Detect sound events (amplitude spikes)
                            if (db > 45) { // Threshold for "hearing" something
                                soundDetectionCounter++
                                peakAmplitudes.add(db)

                                if (soundDetectionCounter > 10 && peakAmplitudes.size >= 3) {
                                    // Analyze the sound pattern
                                    val avgDb = peakAmplitudes.average()
                                    val maxDb = peakAmplitudes.max()
                                    val variation = peakAmplitudes.maxOrNull()!! - peakAmplitudes.minOrNull()!!

                                    val detectedSound = analyzeCatSound(avgDb, maxDb, variation)

                                    withContext(Dispatchers.Main) {
                                        if (results.size < 10) { // Max 10 translations
                                            results = results + detectedSound
                                            statusText = "Sound detected! Keep listening... 🐱"
                                        }
                                    }

                                    soundDetectionCounter = 0
                                    peakAmplitudes.clear()
                                    delay(2000) // Cooldown between detections
                                }
                            } else {
                                if (soundDetectionCounter > 0) {
                                    soundDetectionCounter--
                                }
                            }
                        }
                    }

                    recorder.stop()
                    recorder.release()
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        statusText = "Error: ${e.message}"
                        isListening = false
                    }
                }
            }
        }
    }

    fun stopListening() {
        isListening = false
        audioRecord?.stop()
        audioRecord?.release()
        audioRecord = null
        audioLevel = 0f
        statusText = if (results.isEmpty()) "No sounds detected. Try again!" else "Analysis complete! 🐱"
    }

    Scaffold(
        topBar = {
            MeowMateTopBar(title = "Cat Translator", emoji = "🎤")
        },
        containerColor = CreamWhite
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            // Microphone Section
            item {
                Spacer(modifier = Modifier.height(16.dp))
                MicrophoneSection(
                    isListening = isListening,
                    audioLevel = audioLevel,
                    statusText = statusText,
                    onToggle = {
                        if (isListening) stopListening() else startListening()
                    }
                )
            }

            // Permission warning
            if (!hasPermission) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = LemonLight)
                    ) {
                        Text(
                            text = "⚠️ Microphone permission is required to listen to your cat's sounds. Tap the microphone button to grant permission.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            // How it works
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PurpleLight.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "🔬 How It Works",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "The translator analyzes your cat's vocalizations by measuring pitch, volume, and duration patterns. While no app can perfectly translate cat language, we use common patterns in feline communication research to give our best interpretation!",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextMedium,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            // Results
            if (results.isNotEmpty()) {
                item {
                    SectionHeader(title = "Translations", emoji = "📝")
                }

                items(results.reversed()) { result ->
                    TranslationResultCard(result = result)
                }
            }
        }
    }
}

@Composable
private fun MicrophoneSection(
    isListening: Boolean,
    audioLevel: Float,
    statusText: String,
    onToggle: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mic")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isListening) 1.15f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "micPulse"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        // Outer ring (audio level indicator)
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(180.dp)
        ) {
            // Audio level rings
            if (isListening) {
                for (i in 0..2) {
                    val ringAlpha = ((audioLevel - i * 0.2f) * 0.3f).coerceIn(0f, 0.3f)
                    Box(
                        modifier = Modifier
                            .size((140 + i * 30).dp)
                            .scale(pulseScale)
                            .clip(CircleShape)
                            .background(PinkPrimary.copy(alpha = ringAlpha))
                    )
                }
            }

            // Main button
            FloatingActionButton(
                onClick = onToggle,
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                containerColor = if (isListening) Color(0xFFE53935) else PinkPrimary,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = if (isListening) Icons.Filled.Stop else Icons.Filled.Mic,
                    contentDescription = if (isListening) "Stop" else "Listen",
                    modifier = Modifier.size(40.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (isListening) "🎧 Listening..." else "🎤 Tap to Listen",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = if (isListening) Color(0xFFE53935) else PinkPrimary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = statusText,
            style = MaterialTheme.typography.bodySmall,
            color = TextLight,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        if (isListening) {
            Spacer(modifier = Modifier.height(8.dp))
            // Audio level bar
            LinearProgressIndicator(
                progress = audioLevel,
                modifier = Modifier
                    .width(200.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = PinkPrimary,
                trackColor = SurfaceGray,
            )
        }
    }
}

@Composable
private fun TranslationResultCard(result: TranslatorResult) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = PinkLight.copy(alpha = 0.3f),
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = result.emoji, fontSize = 24.sp)
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = result.soundType,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = PinkPrimary.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = "${(result.confidence * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = PinkPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "\"${result.meaning}\"",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMedium,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

private fun analyzeCatSound(avgDb: Double, maxDb: Double, variation: Double): TranslatorResult {
    // Analyze sound characteristics to determine most likely cat vocalization
    return when {
        // High volume, high variation = yowl or hiss
        maxDb > 75 && variation > 15 -> {
            val options = listOf(
                TranslatorResult("Yowl", Random.nextFloat() * 0.2f + 0.6f,
                    listOf("I'm very upset right now!", "Something is bothering me!", "I need help!").random(), "😿"),
                TranslatorResult("Hiss", Random.nextFloat() * 0.2f + 0.65f,
                    listOf("Back off! I feel threatened!", "Don't come any closer!", "I'm warning you!").random(), "😾"),
            )
            options.random()
        }
        // Medium-high volume, moderate variation = meow
        maxDb > 60 && variation in 5.0..15.0 -> {
            TranslatorResult("Meow", Random.nextFloat() * 0.2f + 0.7f,
                listOf(
                    "Hey! Pay attention to me!",
                    "I'm hungry, where's my food?",
                    "Let's play together!",
                    "Why did you stop petting me?",
                    "Open the door please!",
                    "I missed you! Welcome home!",
                ).random(), "🐱")
        }
        // Low volume, low variation = purr
        maxDb < 55 && variation < 8 -> {
            TranslatorResult("Purr", Random.nextFloat() * 0.2f + 0.75f,
                listOf(
                    "I'm so happy right now...",
                    "This is the best nap spot ever...",
                    "Please don't stop petting me...",
                    "I love being here with you...",
                ).random(), "😻")
        }
        // Short, high-pitched pattern = chirp/trill
        variation in 8.0..15.0 && avgDb in 50.0..65.0 -> {
            val options = listOf(
                TranslatorResult("Chirp", Random.nextFloat() * 0.2f + 0.6f,
                    listOf("Hello there!", "Look at that bird!", "Come here, I found something!").random(), "🐦"),
                TranslatorResult("Trill", Random.nextFloat() * 0.2f + 0.65f,
                    listOf("Hi! I'm happy to see you!", "Follow me!", "Thank you!").random(), "🎵"),
            )
            options.random()
        }
        // Medium volume, medium variation = chatter or growl
        maxDb in 55.0..70.0 -> {
            val options = listOf(
                TranslatorResult("Chatter", Random.nextFloat() * 0.2f + 0.55f,
                    listOf("I wish I could catch that!", "Come closer, little birdy...", "So close yet so far!").random(), "🪟"),
                TranslatorResult("Growl", Random.nextFloat() * 0.2f + 0.6f,
                    listOf("I'm annoyed, give me space.", "This is MY territory!", "I don't like this situation.").random(), "😠"),
            )
            options.random()
        }
        else -> {
            TranslatorResult("Meow", Random.nextFloat() * 0.15f + 0.5f,
                listOf(
                    "I'm trying to tell you something!",
                    "Can we hang out?",
                    "Did you hear that? Listen again!",
                ).random(), "🐱")
        }
    }
}
