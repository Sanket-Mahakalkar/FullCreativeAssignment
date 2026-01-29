package com.example.fullcreativeassignment.viewmodel

import androidx.lifecycle.ViewModel
import com.example.fullcreativeassignment.domain.model.EventUiModel
import com.example.fullcreativeassignment.domain.usecase.HomeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeUseCase: HomeUseCase
): ViewModel() {

    private val _bookedEvents = MutableStateFlow<List<EventUiModel>>(emptyList())
    val bookedEvents: StateFlow<List<EventUiModel>> = _bookedEvents

    fun loadEvents() {
        _bookedEvents.value = homeUseCase()
    }
}