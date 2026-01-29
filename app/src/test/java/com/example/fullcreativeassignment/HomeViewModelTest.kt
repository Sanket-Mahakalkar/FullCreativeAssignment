package com.example.fullcreativeassignment

import com.example.fullcreativeassignment.domain.EventRepository
import com.example.fullcreativeassignment.domain.model.EventUiModel
import com.example.fullcreativeassignment.domain.usecase.HomeUseCase
import com.example.fullcreativeassignment.viewmodel.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private lateinit var viewModel: HomeViewModel
    private lateinit var homeUseCase: HomeUseCase

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        homeUseCase = mock()
        viewModel = HomeViewModel(homeUseCase)
    }

    @Test
    fun `loadEvents emits stored events`() {
        val events = listOf(
            EventUiModel(
                customerName = "John",
                phoneNumber = "9999999999",
                slotId = "SLOT1",
                time = "09-10")
        )

        whenever(homeUseCase.invoke()).thenReturn(events)

        viewModel.loadEvents()

        assertEquals(1, viewModel.bookedEvents.value.size)
        assertEquals("John", viewModel.bookedEvents.value.first().customerName)
    }
}
