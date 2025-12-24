package com.xxs.travel_app.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Category")
data class CategoryEntity(
    @PrimaryKey
    val id: Int,
    val imagePath: String,
    val name: String
)