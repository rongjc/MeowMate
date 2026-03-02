package com.meowmate.ui.screens.knowledge

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.meowmate.data.repository.CatDataRepository
import com.meowmate.ui.components.*
import com.meowmate.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KnowledgeScreen(
    onNavigateToChat: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf("All") }
    val allFacts = remember { CatDataRepository.getCatFacts() }
    val categories = remember { listOf("All") + CatDataRepository.getFactCategories() }

    val filteredFacts = if (selectedCategory == "All") allFacts
    else allFacts.filter { it.category == selectedCategory }

    Scaffold(
        topBar = {
            MeowMateTopBar(title = "Cat Knowledge", emoji = "📚")
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNavigateToChat,
                containerColor = PinkPrimary,
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.padding(bottom = 72.dp)
            ) {
                Icon(Icons.Filled.Chat, contentDescription = "Chat")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ask AI Expert", fontWeight = FontWeight.Bold)
            }
        },
        containerColor = CreamWhite
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(bottom = 140.dp)
        ) {
            // Category Filter Chips
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { category ->
                        CategoryChip(
                            label = when(category) {
                                "All" -> "🐱 All"
                                "Health" -> "🏥 Health"
                                "Behavior" -> "😺 Behavior"
                                "Nutrition" -> "🍽️ Nutrition"
                                "Breeds" -> "🐈 Breeds"
                                "Fun Facts" -> "🎉 Fun Facts"
                                "Care" -> "💝 Care"
                                else -> category
                            },
                            isSelected = selectedCategory == category,
                            onClick = { selectedCategory = category }
                        )
                    }
                }
            }

            // Results count
            item {
                Text(
                    text = "${filteredFacts.size} articles",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextLight,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }

            // Fact Cards
            items(filteredFacts) { fact ->
                KnowledgeCard(fact = fact)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun KnowledgeCard(fact: com.meowmate.data.model.CatFact) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = PinkLight.copy(alpha = 0.3f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(text = fact.emoji, fontSize = 24.sp)
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = fact.category.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = PinkPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = fact.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextDark
                    )
                }
                Text(
                    text = if (expanded) "▲" else "▼",
                    color = TextLight,
                    fontSize = 14.sp
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = DividerGray)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = fact.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextMedium,
                    lineHeight = 22.sp
                )
            }
        }
    }
}
