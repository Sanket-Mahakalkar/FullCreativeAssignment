package com.example.fullcreativeassignment.domain.model

data class CreateEventRequest(
    val customerName: String,
    val phoneNumber: String,
    val slotId: String,
    val time: String
)
