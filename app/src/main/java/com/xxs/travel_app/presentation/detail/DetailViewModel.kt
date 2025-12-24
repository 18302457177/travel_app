package com.xxs.travel_app.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xxs.travel_app.app.Route
import com.xxs.travel_app.repository.DetailRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class DetailViewModel(
    private val detailRepository: DetailRepository,
    private val routeParams: Route.Detail
): ViewModel() {
    private val _mState = MutableStateFlow(DetailState())
    val state = _mState.onStart {
        initData()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        _mState.value
    )

    private suspend fun initData(){
        if(routeParams.isPopular){
            val popularDetail = detailRepository.getPopularById(routeParams.id)
            _mState.update { it.copy(popularEntity = popularDetail) }
        }else{
            val detail = detailRepository.getItemById(routeParams.id)
            _mState.update { it.copy(itemEntity = detail) }
        }
    }
}