package com.moviles.examen2.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.moviles.examen2.data.AppContainer
import com.moviles.examen2.data.Priority
import com.moviles.examen2.data.Status
import com.moviles.examen2.data.Ticket
import com.moviles.examen2.data.repository.TicketRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TicketDetailUiState(
    val ticket: Ticket? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class TicketDetailViewModel(private val repository: TicketRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(TicketDetailUiState())
    val uiState: StateFlow<TicketDetailUiState> = _uiState.asStateFlow()

    fun loadTicket(id: String) {
        viewModelScope.launch {
            repository.tickets.collect { list ->
                val ticket = list.find { it.id == id }
                _uiState.update {
                    it.copy(
                        ticket = ticket,
                        isLoading = false,
                        errorMessage = if (ticket == null) "Ticket not found" else null
                    )
                }
            }
        }
    }

    fun updateStatus(id: String, status: Status) {
        viewModelScope.launch { repository.updateStatus(id, status) }
    }

    fun updatePriority(id: String, priority: Priority) {
        viewModelScope.launch { repository.updatePriority(id, priority) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer { TicketDetailViewModel(AppContainer.ticketRepository) }
        }
    }
}
