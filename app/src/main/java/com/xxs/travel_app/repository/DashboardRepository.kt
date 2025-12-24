package com.xxs.travel_app.repository

import com.xxs.travel_app.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DashboardRepository (
    private val database: AppDatabase
){
    suspend fun getLocations() = withContext(Dispatchers.IO){
        database.locationDao().getAllLocations()
    }

    suspend fun getBanners() = withContext(Dispatchers.IO){
        database.bannerDao().getAllBanners()
    }

    suspend fun getCategories() = withContext(Dispatchers.IO){
        database.categoryDao().getAllCategories()
    }

    suspend fun getPopulars() = withContext(Dispatchers.IO){
        database.popularDao().getAllPopulars()
    }
    suspend fun getRecommends() = withContext(Dispatchers.IO){
        database.itemDao().getAllItems()
    }
}