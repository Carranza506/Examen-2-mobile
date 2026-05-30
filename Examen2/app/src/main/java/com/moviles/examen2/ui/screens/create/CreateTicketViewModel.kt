package com.moviles.examen2.ui.screens.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.moviles.examen2.data.AppContainer
import com.moviles.examen2.data.Category
import com.moviles.examen2.data.Priority
import com.moviles.examen2.data.repository.ApiResult
import com.moviles.examen2.data.repository.TicketRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CreateTicketUiState(
    val title: String = "",
    val description: String = "",
    val supplier: String = "",
    val category: Category? = null,
    val priority: Priority = Priority.MEDIUM,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)

class CreateTicketViewModel(private val repository: TicketRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateTicketUiState())
    val uiState: StateFlow<CreateTicketUiState> = _uiState.asStateFlow()

    fun onTitleChange(value: String) {
        _uiState.update { it.copy(title = value, errorMessage = null) }
    }

    fun onDescriptionChange(value: String) {
        _uiState.update { it.copy(description = value, errorMessage = null) }
    }

    fun onSupplierChange(value: String) {
        _uiState.update { it.copy(supplier = value, errorMessage = null) }
    }

    fun onCategoryChange(value: Category) {
        _uiState.update { it.copy(category = value) }
    }

    fun onPriorityChange(value: Priority) {
        _uiState.update { it.copy(priority = value) }
    }

    fun onSubmit() {
        val state = _uiState.value
        when {
            state.title.isBlank() -> {
                _uiState.update { it.copy(errorMessage = "Title is required") }
                return
            }
            state.description.isBlank() -> {
                _uiState.update { it.copy(errorMessage = "Description is required") }
                return
            }
            state.supplier.isBlank() -> {
                _uiState.update { it.copy(errorMessage = "Supplier is required") }
                return
            }
            state.category == null -> {
                _uiState.update { it.copy(errorMessage = "Please select a category") }
                return
            }
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            when (val result = repository.createTicket(
                title = state.title,
                priority = state.priority,
                supplier = state.supplier,
                category = state.category!!,
                description = state.description
            )) {
                is ApiResult.Success -> _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                is ApiResult.Error -> _uiState.update {
                    it.copy(isLoading = false, errorMessage = result.message)
                }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer { CreateTicketViewModel(AppContainer.ticketRepository) }
        }
    }
}
