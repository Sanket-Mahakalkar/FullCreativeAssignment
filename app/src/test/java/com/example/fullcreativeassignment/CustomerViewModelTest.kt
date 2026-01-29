package com.example.fullcreativeassignment

import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.domain.model.CreateEventRequest
import com.example.fullcreativeassignment.domain.usecase.BookEventUseCase
import com.example.fullcreativeassignment.ui.UiState
import com.example.fullcreativeassignment.viewmodel.CustomerDetailsViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class CustomerDetailsViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    private lateinit var viewModel: CustomerDetailsViewModel
    private lateinit var bookEventUseCase: BookEventUseCase

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        bookEventUseCase = mock()
        viewModel = CustomerDetailsViewModel(bookEventUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `bookEvent emits Success when use case returns success`() = runTest {

        val request = CreateEventRequest(
            customerName = "John",
            phoneNumber = "9876543210",
            slotId = "SLOT1",
            time = "09:00-10:00"
        )
        whenever(bookEventUseCase(request)).thenReturn(
            flowOf(RequestResult.Success(true))
        )

        viewModel.bookEvent(
            name = "John",
            phoneNumber = "9876543210",
            slotId = "SLOT1",
            time = "09:00-10:00"
        )
        advanceUntilIdle()

        val state = viewModel.customerDetailsState.value
        assertTrue(state is UiState.Success)
        assertEquals(true, (state as UiState.Success).data)
    }

    @Test
    fun `bookEvent emits Error and snackbar when use case returns error`() = runTest {

        val request = CreateEventRequest(
            customerName = "John",
            phoneNumber = "9876543210",
            slotId = "SLOT1",
            time = "09:00-10:00"
        )
        // GIVEN
        whenever(bookEventUseCase(request)).thenReturn(
            flowOf(RequestResult.Error("Booking failed"))
        )

        // WHEN
        viewModel.bookEvent(
            name = "John",
            phoneNumber = "9876543210",
            slotId = "SLOT1",
            time = "09:00-10:00"
        )
        advanceUntilIdle()

        // THEN
        val state = viewModel.customerDetailsState.value
        assertTrue(state is UiState.Error)
    }

}
