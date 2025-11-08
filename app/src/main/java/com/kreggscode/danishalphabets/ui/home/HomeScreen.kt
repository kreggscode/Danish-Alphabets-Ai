package com.kreggscode.danishalphabets.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.kreggscode.danishalphabets.ui.components.GlassCard

data class HomeCardItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit,
    onScannerClick: () -> Unit,
    isDarkMode: Boolean,
    onThemeToggle: () -> Unit
) {
    val homeCards = listOf(
        HomeCardItem(
            "Danish Alphabet",
            "Det Danske Alfabet - Learn all 29 letters",
            Icons.Default.Abc,
            "alphabet"
        ),
        HomeCardItem(
            "Special Letters",
            "Særlige Bogstaver - Æ, Ø, Å",
            Icons.Default.Star,
            "special_letters"
        ),
        HomeCardItem(
            "Basic Words",
            "Grundlæggende Ord - Essential vocabulary",
            Icons.Default.Book,
            "words"
        ),
        HomeCardItem(
            "Common Phrases",
            "Almindelige Sætninger - Everyday expressions",
            Icons.Default.Chat,
            "phrases"
        ),
        HomeCardItem(
            "Numbers & Counting",
            "Tal og Optælling - Danish number system",
            Icons.Default.Numbers,
            "numbers"
        ),
        HomeCardItem(
            "Danish Culture",
            "Dansk Kultur - Cultural context",
            Icons.Default.Public,
            "culture"
        ),
        HomeCardItem(
            "AI Assistant",
            "Ask questions about Danish language",
            Icons.Default.AutoAwesome,
            "chat"
        ),
        HomeCardItem(
            "Object Scanner",
            "Scan objects for Danish translations",
            Icons.Default.CameraAlt,
            "scanner"
        )
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Danish Alphabets AI",
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                actions = {
                    IconButton(onClick = onThemeToggle) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.LightMode 
                                         else Icons.Default.DarkMode,
                            contentDescription = "Toggle theme"
                        )
                    }
                    IconButton(onClick = onScannerClick) {
                        Icon(
                            imageVector = Icons.Default.CameraAlt,
                            contentDescription = "Scanner"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(homeCards) { card ->
                GlassCard(
                    onClick = { onNavigate(card.route) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = card.icon,
                                contentDescription = null,
                                modifier = Modifier.size(40.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = card.title,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = card.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = "Navigate",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}
