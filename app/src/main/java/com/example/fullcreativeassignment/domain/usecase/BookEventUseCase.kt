package com.example.fullcreativeassignment.domain.usecase

import android.R.attr.phoneNumber
import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.domain.EventRepository
import com.example.fullcreativeassignment.domain.model.CreateEventRequest
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BookEventUseCase @Inject constructor(
    private val repository: EventRepository
) {
    operator fun invoke(
        request: CreateEventRequest
    ): Flow<RequestResult<Boolean>> {
        return repository.bookEvent(request)
    }
}