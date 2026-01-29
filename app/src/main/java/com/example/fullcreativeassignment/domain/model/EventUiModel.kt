package com.example.fullcreativeassignment.domain.model

data class EventUiModel(
    val customerName: String,
    val phoneNumber: String,
    val time: String,
    val slotId: String
)

fun List<CreateEventRequest>.toUiModel(): List<EventUiModel> {
    return map {
        EventUiModel(
            customerName = it.customerName,
            phoneNumber = it.phoneNumber,
            time = it.time,
            slotId = it.slotId
        )
    }
}