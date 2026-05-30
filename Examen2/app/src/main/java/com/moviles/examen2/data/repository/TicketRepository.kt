package com.moviles.examen2.data.repository

import com.moviles.examen2.data.Category
import com.moviles.examen2.data.Priority
import com.moviles.examen2.data.Status
import com.moviles.examen2.data.Ticket
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

class TicketRepository {

    private val _tickets = MutableStateFlow(initialMockTickets())
    val tickets: StateFlow<List<Ticket>> = _tickets

    suspend fun getTickets(): ApiResult<List<Ticket>> {
        return ApiResult.Success(_tickets.value)
    }

    suspend fun createTicket(
        title: String,
        priority: Priority,
        supplier: String,
        category: Category,
        description: String
    ): ApiResult<Ticket> {
        val newTicket = Ticket(
            id = UUID.randomUUID().toString().take(8).uppercase(),
            title = title,
            priority = priority,
            status = Status.OPEN,
            supplier = supplier,
            createdAt = "2026-05-30",
            category = category,
            description = description
        )
        _tickets.value = (_tickets.value + newTicket).sortedByPriority()
        return ApiResult.Success(newTicket)
    }

    suspend fun updateStatus(id: String, status: Status): ApiResult<Ticket> {
        val list = _tickets.value.toMutableList()
        val index = list.indexOfFirst { it.id == id }
        if (index == -1) return ApiResult.Error("Ticket not found")
        val updated = list[index].copy(status = status)
        list[index] = updated
        _tickets.value = list
        return ApiResult.Success(updated)
    }

    suspend fun updatePriority(id: String, priority: Priority): ApiResult<Ticket> {
        val list = _tickets.value.toMutableList()
        val index = list.indexOfFirst { it.id == id }
        if (index == -1) return ApiResult.Error("Ticket not found")
        val updated = list[index].copy(priority = priority)
        list[index] = updated
        _tickets.value = list.sortedByPriority()
        return ApiResult.Success(updated)
    }
}

private fun List<Ticket>.sortedByPriority() = sortedWith(
    compareBy { when (it.priority) { Priority.HIGH -> 0; Priority.MEDIUM -> 1; Priority.LOW -> 2 } }
)

private fun initialMockTickets() = listOf(
    Ticket(
        id = "T001",
        title = "Sticker pack shortage — WC2026 Group A",
        priority = Priority.HIGH,
        status = Status.OPEN,
        supplier = "Editorial Panini S.A.",
        createdAt = "2026-05-10",
        category = Category.INVENTORY,
        description = "Inventory count shows 2,400 sticker packs missing from the Group A allocation. Distribution to retailers in CR and PA cannot proceed until resolved."
    ),
    Ticket(
        id = "T002",
        title = "Late shipment to San José distribution center",
        priority = Priority.HIGH,
        status = Status.IN_PROGRESS,
        supplier = "LogiPack CR",
        createdAt = "2026-05-12",
        category = Category.LOGISTICS,
        description = "Shipment #CR-2026-05 departed Mexico City 72 hours behind schedule. ETA now June 4. Retailer pre-orders at risk of missing the release window."
    ),
    Ticket(
        id = "T004",
        title = "Damaged collector tins — batch #CR-442",
        priority = Priority.HIGH,
        status = Status.IN_PROGRESS,
        supplier = "LogiPack CR",
        createdAt = "2026-05-15",
        category = Category.LOGISTICS,
        description = "340 of 1,200 collector tins in batch CR-442 arrived with dented lids. Root cause under investigation. Replacement batch requested from central warehouse."
    ),
    Ticket(
        id = "T003",
        title = "Wrong label on WC2026 premium album boxes",
        priority = Priority.MEDIUM,
        status = Status.OPEN,
        supplier = "DistribuPack Norte",
        createdAt = "2026-05-14",
        category = Category.DISTRIBUTION,
        description = "Spanish-language label applied to English-edition premium album boxes shipped to Belize and Jamaica. Recall of approximately 800 units required."
    ),
    Ticket(
        id = "T005",
        title = "Provider delay — gold sticker series week 3",
        priority = Priority.MEDIUM,
        status = Status.RESOLVED,
        supplier = "Editorial Panini S.A.",
        createdAt = "2026-05-08",
        category = Category.PROVIDER,
        description = "Printing delay for gold-foil sticker series (items 450–500) pushed delivery from May 6 to May 20. Resolved after an expedited production run was approved."
    ),
    Ticket(
        id = "T006",
        title = "Inventory count discrepancy — warehouse B",
        priority = Priority.LOW,
        status = Status.CLOSED,
        supplier = "DistribuPack Norte",
        createdAt = "2026-05-01",
        category = Category.INVENTORY,
        description = "Physical count in Warehouse B showed a 47-unit surplus vs system records for series 200–250. Attributed to a data-entry error. Records corrected and closed."
    )
).sortedByPriority()
