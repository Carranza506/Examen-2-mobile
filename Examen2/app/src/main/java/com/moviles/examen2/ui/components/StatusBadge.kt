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
import com.moviles.examen2.data.Status
import com.moviles.examen2.ui.theme.AppPrimary
import com.moviles.examen2.ui.theme.AppSecondaryText
import com.moviles.examen2.ui.theme.AppSuccess
import com.moviles.examen2.ui.theme.AppWarning

@Composable
fun StatusBadge(status: Status) {
    val color = when (status) {
        Status.OPEN -> AppPrimary
        Status.IN_PROGRESS -> AppWarning
        Status.RESOLVED -> AppSuccess
        Status.CLOSED -> AppSecondaryText
    }
    Text(
        text = status.label,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White,
        modifier = Modifier
            .background(color, RoundedCornerShape(6.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
