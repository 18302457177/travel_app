package com.xxs.travel_app.di

import com.xxs.travel_app.presentation.dashboard.DashboardViewModel
import com.xxs.travel_app.presentation.detail.DetailViewModel
import com.xxs.travel_app.presentation.ticket.TicketViewModel
import com.xxs.travel_app.repository.DashboardRepository
import com.xxs.travel_app.repository.DetailRepository
import com.xxs.travel_app.repository.TicketRepository
import com.xxs.travel_app.room.AppDatabase
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module{
    single{ AppDatabase.getInstance(get()) }
    singleOf(::DashboardRepository)
    singleOf(::DetailRepository)
    singleOf(::TicketRepository)
    viewModelOf(::DashboardViewModel)
    viewModelOf(::DetailViewModel)
    viewModelOf(::TicketViewModel)
}
