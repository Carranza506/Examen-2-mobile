package com.moviles.examen2.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.moviles.examen2.core.FeatureFlags
import com.moviles.examen2.ui.theme.AppPrimary
import com.moviles.examen2.ui.theme.AppSecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeatureFlagsScreen() {
    var canCreateTicket by remember { mutableStateOf(FeatureFlags.canCreateTicket) }
    var canUpdatePriority by remember { mutableStateOf(FeatureFlags.canUpdatePriority) }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Settings") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = AppPrimary,
                titleContentColor = Color.White
            )
        )
        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            FlagRow(
                name = "Ticket Creation",
                description = "Allow users to create new support tickets",
                checked = canCreateTicket,
                onCheckedChange = {
                    canCreateTicket = it
                    FeatureFlags.canCreateTicket = it
                }
            )
            HorizontalDivider()
            FlagRow(
                name = "Priority Updates",
                description = "Allow agents to change ticket priority",
                checked = canUpdatePriority,
                onCheckedChange = {
                    canUpdatePriority = it
                    FeatureFlags.canUpdatePriority = it
                }
            )
        }
    }
}

@Composable
private fun FlagRow(
    name: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
            Text(text = name, style = MaterialTheme.typography.titleMedium)
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = AppSecondaryText
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = AppPrimary)
        )
    }
}
