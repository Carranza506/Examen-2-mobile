package com.moviles.examen2.ui.screens.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.moviles.examen2.core.FeatureFlags
import com.moviles.examen2.data.Priority
import com.moviles.examen2.data.Status
import com.moviles.examen2.data.Ticket
import com.moviles.examen2.ui.components.PriorityBadge
import com.moviles.examen2.ui.components.SectionHeader
import com.moviles.examen2.ui.components.StatusBadge
import com.moviles.examen2.ui.theme.AppPrimary
import com.moviles.examen2.ui.theme.AppSecondaryText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicketDetailScreen(
    ticketId: String,
    viewModel: TicketDetailViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(ticketId) { viewModel.loadTicket(ticketId) }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Text(
                    text = uiState.ticket?.title ?: "Ticket Detail",
                    maxLines = 1
                )
            },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = AppPrimary,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
            )
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = AppPrimary
                )
                uiState.errorMessage != null -> Text(
                    text = uiState.errorMessage!!,
                    modifier = Modifier.align(Alignment.Center)
                )
                uiState.ticket != null -> DetailContent(
                    ticket = uiState.ticket!!,
                    onStatusChange = { viewModel.updateStatus(ticketId, it) },
                    onPriorityChange = { viewModel.updatePriority(ticketId, it) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailContent(
    ticket: Ticket,
    onStatusChange: (Status) -> Unit,
    onPriorityChange: (Priority) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatusBadge(status = ticket.status)
            PriorityBadge(priority = ticket.priority)
        }
        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader("Details")
        Spacer(modifier = Modifier.height(8.dp))
        InfoRow("ID", ticket.id)
        InfoRow("Category", ticket.category.label)
        InfoRow("Supplier", ticket.supplier)
        InfoRow("Created", ticket.createdAt)
        Spacer(modifier = Modifier.height(16.dp))
        SectionHeader("Description")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = ticket.description, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(24.dp))
        SectionHeader("Change Status")
        Spacer(modifier = Modifier.height(8.dp))
        EnumDropdown(
            label = "Status",
            currentLabel = ticket.status.label,
            options = Status.entries.map { it.label to it },
            onSelect = { onStatusChange(it) }
        )
        if (FeatureFlags.canUpdatePriority) {
            Spacer(modifier = Modifier.height(16.dp))
            SectionHeader("Change Priority")
            Spacer(modifier = Modifier.height(8.dp))
            EnumDropdown(
                label = "Priority",
                currentLabel = ticket.priority.label,
                options = Priority.entries.map { it.label to it },
                onSelect = { onPriorityChange(it) }
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T> EnumDropdown(
    label: String,
    currentLabel: String,
    options: List<Pair<String, T>>,
    onSelect: (T) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = currentLabel,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { (optionLabel, value) ->
                DropdownMenuItem(
                    text = { Text(optionLabel) },
                    onClick = { onSelect(value); expanded = false }
                )
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp)
    ) {
        Text(text = "$label: ", style = MaterialTheme.typography.bodyMedium, color = AppSecondaryText)
        Text(text = value, style = MaterialTheme.typography.bodyMedium)
    }
}
