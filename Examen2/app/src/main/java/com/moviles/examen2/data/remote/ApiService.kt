package com.moviles.examen2.data.remote

import com.moviles.examen2.data.remote.model.CreateTicketRequest
import com.moviles.examen2.data.remote.model.LoginRequest
import com.moviles.examen2.data.remote.model.TicketDto
import com.moviles.examen2.data.remote.model.UpdatePriorityRequest
import com.moviles.examen2.data.remote.model.UpdateStatusRequest
import com.moviles.examen2.data.remote.model.UserDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): UserDto

    @GET("tickets")
    suspend fun getTickets(): List<TicketDto>

    @GET("tickets/{id}")
    suspend fun getTicketById(@Path("id") id: String): TicketDto

    @POST("tickets")
    suspend fun createTicket(@Body request: CreateTicketRequest): TicketDto

    @PATCH("tickets/{id}/status")
    suspend fun updateTicketStatus(
        @Path("id") id: String,
        @Body request: UpdateStatusRequest
    ): TicketDto

    @PATCH("tickets/{id}/priority")
    suspend fun updateTicketPriority(
        @Path("id") id: String,
        @Body request: UpdatePriorityRequest
    ): TicketDto
}
