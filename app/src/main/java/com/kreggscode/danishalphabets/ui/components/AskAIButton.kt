package com.kreggscode.danishalphabets.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kreggscode.danishalphabets.ui.theme.Indigo
import com.kreggscode.danishalphabets.ui.theme.Purple

@Composable
fun AskAIButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
        ) {
            // Gradient background
            Spacer(
                modifier = Modifier
                    .matchParentSize()
            )
        }
        Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = "Ask AI",
            modifier = Modifier.size(18.dp),
            tint = Indigo
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = "Ask AI",
            style = MaterialTheme.typography.labelLarge,
            color = Purple
        )
    }
}
