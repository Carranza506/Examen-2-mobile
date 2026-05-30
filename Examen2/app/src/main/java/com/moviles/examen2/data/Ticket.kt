package com.moviles.examen2.data

enum class Priority(val label: String) {
    HIGH("High"),
    MEDIUM("Medium"),
    LOW("Low")
}

enum class Status(val label: String) {
    OPEN("Open"),
    IN_PROGRESS("In Progress"),
    RESOLVED("Resolved"),
    CLOSED("Closed")
}

enum class Category(val label: String) {
    INVENTORY("Inventory"),
    LOGISTICS("Logistics"),
    DISTRIBUTION("Distribution"),
    PROVIDER("Provider")
}

data class Ticket(
    val id: String,
    val title: String,
    val priority: Priority,
    val status: Status,
    val supplier: String,
    val createdAt: String,
    val category: Category,
    val description: String
)
