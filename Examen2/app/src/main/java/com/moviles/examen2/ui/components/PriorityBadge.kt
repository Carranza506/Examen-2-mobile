package com.moviles.examen2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.moviles.examen2.data.Priority
import com.moviles.examen2.ui.theme.AppAccent
import com.moviles.examen2.ui.theme.AppSuccess
import com.moviles.examen2.ui.theme.AppWarning

@Composable
fun PriorityBadge(priority: Priority) {
    val color = when (priority) {
        Priority.HIGH -> AppAccent
        Priority.MEDIUM -> AppWarning
        Priority.LOW -> AppSuccess
    }
    Text(
        text = priority.label,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White,
        modifier = Modifier
            .background(color, RoundedCornerShape(6.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
