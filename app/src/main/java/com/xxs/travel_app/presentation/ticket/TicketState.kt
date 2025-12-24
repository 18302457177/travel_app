package com.xxs.travel_app.presentation.ticket

import com.xxs.travel_app.room.ItemEntity
import com.xxs.travel_app.room.PopularEntity

data class TicketState(
    val itemEntity: ItemEntity? = null,
    val popularEntity: PopularEntity? = null
)
