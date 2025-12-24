package com.xxs.travel_app.presentation.detail

import com.xxs.travel_app.room.ItemEntity
import com.xxs.travel_app.room.PopularEntity

data class DetailState(
    val itemEntity: ItemEntity? = null,
    val popularEntity: PopularEntity? = null
)
