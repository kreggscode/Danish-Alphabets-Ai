package com.kreggscode.danishalphabets.ui.alphabet

import android.app.Application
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kreggscode.danishalphabets.data.repository.AlphabetRepository
import com.kreggscode.danishalphabets.ui.components.AskAIButton
import com.kreggscode.danishalphabets.ui.components.GlassCard
import com.kreggscode.danishalphabets.ui.components.SpeakButton
import com.kreggscode.danishalphabets.ui.theme.DanishRed
import com.kreggscode.danishalphabets.utils.TTSManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LetterDetailScreen(
    position: Int,
    onBackClick: () -> Unit,
    onAskAI: (String) -> Unit
) {
    val repository = AlphabetRepository()
    val letter = repository.getLetterByPosition(position)
    val context = LocalContext.current
    val ttsManager = remember { TTSManager(context) }
    var isSpeaking by remember { mutableStateOf(false) }
    
    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
        }
    }
    
    if (letter == null) {
        Box(modifier = Modifier.fillMaxSize()) {
            Text("Letter not found")
        }
        return
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${letter.uppercase} ${letter.lowercase}") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                actions = {
                    AskAIButton(
                        onClick = { onAskAI("${letter.uppercase} ${letter.lowercase}") }
                    )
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
            // Letter display
            item {
                GlassCard {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${letter.uppercase} ${letter.lowercase}",
                                style = MaterialTheme.typography.displayLarge,
                                color = if (letter.isSpecial) DanishRed 
                                       else MaterialTheme.colorScheme.primary
                            )
                            SpeakButton(
                                onClick = {
                                    if (isSpeaking) {
                                        ttsManager.stop()
                                        isSpeaking = false
                                    } else {
                                        ttsManager.speak(letter.lowercase)
                                        isSpeaking = true
                                    }
                                },
                                isSpeaking = isSpeaking
                            )
                        }
                        
                        Text(
                            text = "Position: ${letter.position}${if (letter.position == 29) " (Last letter)" else ""}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        
                        if (letter.isSpecial) {
                            Text(
                                text = "Special Danish Letter",
                                style = MaterialTheme.typography.titleSmall,
                                color = DanishRed
                            )
                        }
                        
                        Divider()
                        
                        Text(
                            text = "IPA: ${letter.ipa}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        
                        Text(
                            text = letter.englishApproximation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )
                        
                        Divider()
                        
                        Text(
                            text = letter.pronunciationNotes,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            
            // Example words
            if (letter.exampleWords.isNotEmpty()) {
                item {
                    Text(
                        text = "Example Words",
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
                
                items(letter.exampleWords) { word ->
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
}
