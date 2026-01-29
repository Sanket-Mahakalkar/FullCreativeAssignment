package com.example.fullcreativeassignment.data.api

object FakeResponses {

    const val SLOTS_SUCCESS = """
    {
      "status": "success",
      "message": "Available slots fetched successfully",
      "data": [
        {
          "slotId": "SLOT001",
          "name": "Morning Slot",
          "startTime": "09:00",
          "endTime": "10:00"
        },
        {
          "slotId": "SLOT002",
          "name": "Late Morning Slot",
          "startTime": "10:00",
          "endTime": "11:00"
        },
        {
          "slotId": "SLOT003",
          "name": "Afternoon Slot",
          "startTime": "14:00",
          "endTime": "15:00"
        },
        {
          "slotId": "SLOT004",
          "name": "Evening Slot",
          "startTime": "16:00",
          "endTime": "17:00"
        }
      ]
    }
    """

    const val CREATE_EVENT_SUCCESS = """
    {
      "status": "success",
      "message": "Event booked successfully",
      "data": {
        "eventId": "EVENT_20250201_001"
      }
    }
    """

    const val SLOT_ALREADY_BOOKED = """
    {
      "status": "error",
      "message": "Selected slot is no longer available",
      "errorCode": "SLOT_ALREADY_BOOKED"
    }
    """

    const val ENDPOINT_NOT_FOUND = """
                {
                  "status": "error",
                  "message": "Endpoint not found"
                }
                """

}
