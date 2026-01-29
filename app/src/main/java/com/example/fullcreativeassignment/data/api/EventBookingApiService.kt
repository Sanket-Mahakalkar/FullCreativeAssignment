package com.example.fullcreativeassignment.data.api

import com.example.fullcreativeassignment.data.bean.CoreResponse
import com.example.fullcreativeassignment.data.bean.SlotResponse
import kotlinx.coroutines.flow.Flow
import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.POST

interface EventBookingApiService {

    @GET("slots")
    suspend fun getAvailableSlots(): SlotResponse

    @POST("events")
    suspend fun bookEvent(): CoreResponse
}