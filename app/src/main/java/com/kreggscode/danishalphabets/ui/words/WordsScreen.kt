package com.kreggscode.danishalphabets.ui.words

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.kreggscode.danishalphabets.data.repository.VocabularyRepository
import com.kreggscode.danishalphabets.ui.components.GlassCard
import com.kreggscode.danishalphabets.ui.components.SpeakButton
import com.kreggscode.danishalphabets.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordsScreen(
    onBackClick: () -> Unit
) {
    val repository = VocabularyRepository()
    val words = repository.getCommonWords()
    val context = LocalContext.current
    val ttsManager = remember { TTSManager(context) }
    
    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Basic Danish Words") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Back")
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(words) { word ->
                GlassCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = word.danish,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = word.ipa,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = word.english,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                            word.gender?.let { gender ->
                                Text(
                                    text = "Gender: ${if (gender.name == "COMMON") "en" else "et"}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            word.plural?.let { plural ->
                                Text(
                                    text = "Plural: $plural",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                        SpeakButton(
                            onClick = { ttsManager.speak(word.danish) }
                        )
                    }
                }
            }
        }
    }
}
