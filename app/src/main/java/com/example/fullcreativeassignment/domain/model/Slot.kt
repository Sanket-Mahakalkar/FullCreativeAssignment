package com.example.fullcreativeassignment.domain.model

import com.example.fullcreativeassignment.data.bean.SlotResponse

data class Slot(
    val slotId: String,
    val name: String,
    val startTime: String,
    val endTime: String
)

fun SlotResponse.toDomain(): List<Slot> {
    return data.map {
        Slot(
            slotId = it.slotId,
            name = it.name,
            startTime = it.startTime,
            endTime = it.endTime
        )
    }
}
