package com.moviles.examen2.data.remote.model

import com.google.gson.annotations.SerializedName

data class TicketDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("priority") val priority: String,
    @SerializedName("status") val status: String,
    @SerializedName("supplier") val supplier: String,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("category") val category: String,
    @SerializedName("description") val description: String
)

data class CreateTicketRequest(
    @SerializedName("title") val title: String,
    @SerializedName("priority") val priority: String,
    @SerializedName("supplier") val supplier: String,
    @SerializedName("category") val category: String,
    @SerializedName("description") val description: String
)

data class UpdateStatusRequest(
    @SerializedName("status") val status: String
)

data class UpdatePriorityRequest(
    @SerializedName("priority") val priority: String
)
