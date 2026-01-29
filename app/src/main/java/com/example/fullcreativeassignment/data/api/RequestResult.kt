package com.example.fullcreativeassignment.data.api

sealed interface RequestResult<out D> {
    data class Success<out D>(val data: D) : RequestResult<D>
    data object Loading : RequestResult<Nothing>
    data class Error<out D>(val errorMessage: String) : RequestResult<D>

}