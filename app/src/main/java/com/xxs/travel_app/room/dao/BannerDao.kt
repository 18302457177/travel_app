package com.xxs.travel_app.room.dao

import androidx.room.*
import com.xxs.travel_app.room.BannerEntity

@Dao
interface BannerDao {

    @Query("SELECT * FROM Banner")
    suspend fun getAllBanners(): List<BannerEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBanner(banner: BannerEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBanners(banners: List<BannerEntity>)

    @Delete
    suspend fun deleteBanner(banner: BannerEntity)

    @Update
    suspend fun updateBanner(banner: BannerEntity)
}