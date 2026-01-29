package com.example.fullcreativeassignment.domain

import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.data.bean.SlotResponse
import com.example.fullcreativeassignment.domain.model.CreateEventRequest
import com.example.fullcreativeassignment.domain.model.Slot
import kotlinx.coroutines.flow.Flow

interface EventRepository {

    fun getAvailableSlots(): Flow<RequestResult<SlotResponse>>

    fun bookEvent(request: CreateEventRequest): Flow<RequestResult<Boolean>>

    fun getBookedEvents(): List<CreateEventRequest>
}