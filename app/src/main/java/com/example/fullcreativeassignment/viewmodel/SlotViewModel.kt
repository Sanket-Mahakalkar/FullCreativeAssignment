package com.example.fullcreativeassignment.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.domain.model.Slot
import com.example.fullcreativeassignment.domain.usecase.GetSlotsUseCase
import com.example.fullcreativeassignment.ui.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SlotViewModel @Inject constructor(
    private val getSlotsUseCase: GetSlotsUseCase
) : ViewModel() {
    private val _slotStateFlow = MutableStateFlow<UiState<List<Slot>>>(UiState.Loading)
    val slotState: StateFlow<UiState<List<Slot>>> = _slotStateFlow

    fun loadSlots() = viewModelScope.launch {
        getSlotsUseCase()
            .collectLatest { result ->
                when (result) {
                    is RequestResult.Success -> {
                        _slotStateFlow.value = UiState.Success(result.data)
                    }

                    is RequestResult.Error -> {
                        _slotStateFlow.value = UiState.Error(result.errorMessage)
                    }

                    is RequestResult.Loading -> {
                        _slotStateFlow.value = UiState.Loading
                    }
                }

            }
    }
}