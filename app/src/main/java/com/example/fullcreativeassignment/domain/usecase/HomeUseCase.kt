package com.example.fullcreativeassignment.domain.usecase

import com.example.fullcreativeassignment.domain.EventRepository
import com.example.fullcreativeassignment.domain.model.EventUiModel
import com.example.fullcreativeassignment.domain.model.toUiModel
import javax.inject.Inject

class HomeUseCase @Inject constructor(
    private val eventRepository: EventRepository
) {
    operator fun invoke(): List<EventUiModel> = eventRepository.getBookedEvents()
        .toUiModel()
}