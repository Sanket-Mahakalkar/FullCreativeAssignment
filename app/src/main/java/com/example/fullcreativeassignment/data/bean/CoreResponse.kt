package com.example.fullcreativeassignment.data.bean

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

open class CoreResponse {
    var errorCode: String? = null
    var errorMessage: String? = null

    fun isFailure() : Boolean = errorCode?.isNotBlank() == true
}

fun <T: CoreResponse> Flow<T>.takeSuccess(): Flow<T> = map { response ->
    if(response.isFailure()){
        throw Exception("Server failed with ${response.errorCode} /${response.errorMessage}")
    }
    response
}