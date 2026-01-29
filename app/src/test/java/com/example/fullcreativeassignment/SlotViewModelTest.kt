package com.example.fullcreativeassignment

import com.example.fullcreativeassignment.data.api.RequestResult
import com.example.fullcreativeassignment.domain.model.Slot
import com.example.fullcreativeassignment.domain.usecase.GetSlotsUseCase
import com.example.fullcreativeassignment.ui.UiState
import com.example.fullcreativeassignment.viewmodel.SlotViewModel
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
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class SlotViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    private lateinit var viewModel: SlotViewModel
    private lateinit var getSlotsUseCase: GetSlotsUseCase

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        getSlotsUseCase = mock()
        viewModel = SlotViewModel(getSlotsUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadSlots emits Success when use case returns success`() = runTest {

        val slots = listOf(
            Slot("SLOT1", "Morning", "09:00", "10:00")
        )

        whenever(getSlotsUseCase()).thenReturn(
            flowOf(RequestResult.Success(slots))
        )

        viewModel.loadSlots()
        advanceUntilIdle()


        val state = viewModel.slotState.value
        assertTrue(state is UiState.Success)
        assertEquals(slots, (state as UiState.Success).data)
    }

    @Test
    fun `loadSlots emits error state when repository fails`() = runTest {
        whenever(getSlotsUseCase.invoke()).thenReturn(
            flowOf(RequestResult.Error("Failed to load slots"))
        )
        viewModel.loadSlots()
        advanceUntilIdle()
        val state = viewModel.slotState.value
        assertTrue(state is UiState.Error)
    }
}
