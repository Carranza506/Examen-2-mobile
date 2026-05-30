package com.moviles.examen2.data

import com.moviles.examen2.data.repository.TicketRepository

object AppContainer {
    val ticketRepository: TicketRepository by lazy {
        TicketRepository()
    }
}
