package com.meowmate.data.model

data class KnowledgeArticle(
    val id: String,
    val title: String,
    val category: String,
    val emoji: String,
    val content: String
)

data class CatSound(
    val id: String,
    val name: String,
    val emoji: String,
    val meaning: String,
    val description: String,
    val whenHeard: String,
    val howToRespond: String,
    val waveform: String
)

data class CatBehavior(
    val id: String,
    val name: String,
    val emoji: String,
    val mood: String,
    val meaning: String,
    val context: String
)

data class ChatMessage(
    val id: String,
    val content: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

data class GameState(
    val gameId: String,
    val score: Int = 0,
    val isPlaying: Boolean = false,
    val timeLeft: Int = 60
)

data class TVChannel(
    val id: String,
    val name: String,
    val emoji: String,
    val isPlaying: Boolean = false
)
