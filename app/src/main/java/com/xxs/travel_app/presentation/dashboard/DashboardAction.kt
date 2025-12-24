package com.xxs.travel_app.presentation.dashboard

import com.xxs.travel_app.room.CategoryEntity
import com.xxs.travel_app.room.LocationEntity

sealed interface DashboardAction {
    data class ChangedLocationAction(val location: LocationEntity): DashboardAction
    data class ChangedCategoryAction(val category: CategoryEntity): DashboardAction
}