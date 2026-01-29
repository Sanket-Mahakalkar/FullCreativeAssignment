package com.example.fullcreativeassignment.ui

sealed class UiState<out T> {
    data class Success<out T>(val data: T): UiState<T>()
    object Loading: UiState<Nothing>()
    data class Error(val errorMessage: String): UiState<Nothing>()
}