package com.example.fullcreativeassignment.data.repo

import com.example.fullcreativeassignment.data.api.EventBookingApiService
import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.data.bean.CoreResponse
import com.example.fullcreativeassignment.data.bean.SlotResponse
import com.example.fullcreativeassignment.data.bean.takeSuccess
import com.example.fullcreativeassignment.domain.EventRepository
import com.example.fullcreativeassignment.domain.model.CreateEventRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventRepositoryImpl @Inject constructor(
    private val eventApiService: EventBookingApiService
) : EventRepository {

    private val bookedEvents = mutableListOf<CreateEventRequest>()

    override fun getAvailableSlots(): Flow<RequestResult<SlotResponse>> {
        return flow {
            emit(eventApiService.getAvailableSlots())
        }.takeSuccess().map<SlotResponse, RequestResult<SlotResponse>> {
            RequestResult.Success(it)
        }.onStart {
            RequestResult.Loading
        }.catch {
            emit(RequestResult.Error(it.message ?: "Failed to load slots"))
        }
    }

    override fun bookEvent(request: CreateEventRequest): Flow<RequestResult<Boolean>> {
        return flow {
            emit(eventApiService.bookEvent())
        }.takeSuccess().map<CoreResponse, RequestResult<Boolean>> {
            bookedEvents.add(request)
            RequestResult.Success(true)
        }.onStart { RequestResult.Loading }
            .catch { emit(RequestResult.Error(it.message ?: "Booking Failed")) }
    }

    override fun getBookedEvents(): List<CreateEventRequest> {
        return bookedEvents.toList()
    }


}