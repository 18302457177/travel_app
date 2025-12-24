package com.xxs.travel_app.presentation.dashboard

import com.xxs.travel_app.room.BannerEntity
import com.xxs.travel_app.room.CategoryEntity
import com.xxs.travel_app.room.ItemEntity
import com.xxs.travel_app.room.LocationEntity
import com.xxs.travel_app.room.PopularEntity

data class DashboardState(
    val locations:List<LocationEntity> = emptyList(),
    val location: LocationEntity = LocationEntity(-1,""),
    val banners:List<BannerEntity> = emptyList(),
    val categories:List<CategoryEntity> = emptyList(),
    val category: CategoryEntity = CategoryEntity(-1,"",""),
    val populars:List<PopularEntity> = emptyList(),
    val recommends:List<ItemEntity> = emptyList(),
)
