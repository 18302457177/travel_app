package com.xxs.travel_app.repository

import com.xxs.travel_app.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TicketRepository(
    private val appDatabase: AppDatabase
) {
    suspend fun getItemById(id:Int) = withContext(Dispatchers.IO){
        appDatabase.itemDao().getItemById(id)
    }

    suspend fun getPopularById(id:Int) = withContext(Dispatchers.IO){
        appDatabase.popularDao().getPopularById(id)
    }
}