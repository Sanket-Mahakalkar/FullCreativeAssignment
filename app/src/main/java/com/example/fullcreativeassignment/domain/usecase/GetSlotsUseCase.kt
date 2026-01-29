package com.example.fullcreativeassignment.domain.usecase

import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.domain.EventRepository
import com.example.fullcreativeassignment.domain.model.Slot
import com.example.fullcreativeassignment.domain.model.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetSlotsUseCase @Inject constructor(
    private val eventRepository: EventRepository
) {
    operator fun invoke(): Flow<RequestResult<List<Slot>>> =
        eventRepository.getAvailableSlots()
            .map { result ->
                when (result) {
                    is RequestResult.Success -> {
                        RequestResult.Success(result.data.toDomain())
                    }
                    is RequestResult.Error -> {
                        RequestResult.Error(result.errorMessage)
                    }
                    is RequestResult.Loading -> {
                        RequestResult.Loading
                    }
                }
            }
}