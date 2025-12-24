package com.xxs.travel_app.presentation.ticket

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xxs.travel_app.app.Route
import com.xxs.travel_app.presentation.detail.DetailState
import com.xxs.travel_app.repository.DetailRepository
import com.xxs.travel_app.repository.TicketRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class TicketViewModel(
    private val ticketRepository: TicketRepository,
    private val routeParams: Route.Ticket
): ViewModel() {
    private val _mState = MutableStateFlow(TicketState())
    val state = _mState.onStart {
        initData()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        _mState.value
    )

    private suspend fun initData(){
        if(routeParams.isPopular){
            val popularDetail = ticketRepository.getPopularById(routeParams.id)
            _mState.update { it.copy(popularEntity = popularDetail) }
        }else{
            val detail = ticketRepository.getItemById(routeParams.id)
            _mState.update { it.copy(itemEntity = detail) }
        }
    }
}