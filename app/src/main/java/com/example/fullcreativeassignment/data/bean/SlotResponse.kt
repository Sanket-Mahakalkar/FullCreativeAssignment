package com.example.fullcreativeassignment.data.bean

data class SlotResponse(
    val `data`: List<Data>,
    val message: String,
    val status: String
): CoreResponse()

data class Data(
    val endTime: String,
    val name: String,
    val slotId: String,
    val startTime: String
)