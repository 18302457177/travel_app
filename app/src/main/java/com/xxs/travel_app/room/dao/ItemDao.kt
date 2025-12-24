package com.xxs.travel_app.room.dao

import androidx.room.*
import com.xxs.travel_app.room.ItemEntity

@Dao
interface ItemDao {

    @Query("SELECT * FROM Item")
    suspend fun getAllItems(): List<ItemEntity>

    @Query("SELECT * FROM Item WHERE id = :id")
    suspend fun getItemById(id: Int): ItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ItemEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ItemEntity>)

    @Delete
    suspend fun deleteItem(item: ItemEntity)

    @Update
    suspend fun updateItem(item: ItemEntity)
}