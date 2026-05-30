package com.moviles.examen2.navigation

object AppDestinations {
    const val LOGIN = "login"
    const val TICKET_LIST = "ticket_list"
    const val TICKET_DETAIL = "ticket_detail/{ticketId}"
    const val CREATE_TICKET = "create_ticket"
    const val FEATURE_FLAGS = "feature_flags"

    fun ticketDetail(ticketId: String) = "ticket_detail/$ticketId"
}
