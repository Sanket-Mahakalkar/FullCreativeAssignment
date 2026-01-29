package com.example.fullcreativeassignment.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.domain.model.CreateEventRequest
import com.example.fullcreativeassignment.domain.usecase.BookEventUseCase
import com.example.fullcreativeassignment.ui.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CustomerDetailsViewModel @Inject constructor(
    private val bookEventUseCase: BookEventUseCase
) : ViewModel() {

    private val _customerDetailsStateFlow = MutableStateFlow<UiState<Boolean>>(UiState.Success(false))
    val customerDetailsState: StateFlow<UiState<Boolean>> = _customerDetailsStateFlow

    private val _snackbarEvent = Channel<String>()
    val snackbarEvent = _snackbarEvent.receiveAsFlow()

    fun bookEvent(
        name: String,
        phoneNumber: String,
        slotId: String,
        time: String
    ) {
        viewModelScope.launch {
            if (name.isEmpty() || phoneNumber.isEmpty() || phoneNumber.length != 10) {
                _snackbarEvent.send("Please enter valid details")
                return@launch
            }
            val bookEventRequest = CreateEventRequest(
                customerName = name,
                phoneNumber = phoneNumber,
                slotId = slotId,
                time = time
            )
            bookEventUseCase(bookEventRequest).collectLatest { result ->
                when (result) {
                    is RequestResult.Success -> {
                        _customerDetailsStateFlow.value = UiState.Success(result.data)
                    }

                    is RequestResult.Error -> {
                        _customerDetailsStateFlow.value = UiState.Error(result.errorMessage)
                        _snackbarEvent.send(" Failed to book event: ${result.errorMessage}")
                    }

                    is RequestResult.Loading -> {
                        _customerDetailsStateFlow.value = UiState.Loading
                    }
                }
            }
        }
    }

    fun showSnackbarMessage(message: String) {
        viewModelScope.launch {
            _snackbarEvent.send(message)
        }
    }


}