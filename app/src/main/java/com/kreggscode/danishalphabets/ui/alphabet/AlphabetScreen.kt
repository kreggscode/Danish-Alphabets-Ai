package com.kreggscode.danishalphabets.ui.alphabet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kreggscode.danishalphabets.data.model.DanishLetter
import com.kreggscode.danishalphabets.data.repository.AlphabetRepository
import com.kreggscode.danishalphabets.ui.components.GlassCard
import com.kreggscode.danishalphabets.ui.theme.DanishRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphabetScreen(
    onBackClick: () -> Unit,
    onLetterClick: (Int) -> Unit
) {
    val repository = AlphabetRepository()
    val letters = repository.getAllLetters()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Danish Alphabet (29 Letters)") },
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
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(letters) { letter ->
                LetterCard(
                    letter = letter,
                    onClick = { onLetterClick(letter.position) }
                )
            }
        }
    }
}

@Composable
fun LetterCard(
    letter: DanishLetter,
    onClick: () -> Unit
) {
    GlassCard(
        onClick = onClick,
        modifier = Modifier.aspectRatio(1f)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = letter.uppercase,
                style = MaterialTheme.typography.displayMedium,
                color = if (letter.isSpecial) DanishRed else MaterialTheme.colorScheme.primary
            )
            Text(
                text = letter.lowercase,
                style = MaterialTheme.typography.titleLarge,
                color = if (letter.isSpecial) DanishRed else MaterialTheme.colorScheme.onSurface
            )
            if (letter.isSpecial) {
                Text(
                    text = "Special",
                    style = MaterialTheme.typography.labelSmall,
                    color = DanishRed
                )
            }
        }
    }
}
