package com.example.fullcreativeassignment.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fullcreativeassignment.viewmodel.CustomerDetailsViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDetailScreen(
    slotId: String,
    time: String,
    customerDetailsViewModel: CustomerDetailsViewModel = hiltViewModel()
) {
    val state = customerDetailsViewModel.customerDetailsState.collectAsState()
    val name = remember { mutableStateOf("") }
    val phone = remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }


    LaunchedEffect("once") {
        customerDetailsViewModel.snackbarEvent.collectLatest { msg ->
            snackbarHostState.showSnackbar(
                message = msg,
                duration = SnackbarDuration.Long,
                withDismissAction = true
            )
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Customer Detail Screen",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        })
    { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Selected Slot: $time")
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = name.value,
                onValueChange = {
                    name.value = it
                },
                label = {
                    Text("Name")
                },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                    keyboardType = KeyboardType.Text
                ),
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = phone.value,
                onValueChange = {
                    phone.value = it
                },
                label = {
                    Text("Phone Number")
                },
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done,
                    keyboardType = KeyboardType.Phone
                ),
                modifier = Modifier.fillMaxWidth()
            )


            Spacer(Modifier.height(24.dp))


            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = state !is UiState.Loading,
                onClick = {
                    customerDetailsViewModel.bookEvent(
                        name.value,
                        phone.value,
                        slotId,
                        time
                    )
                }
            ) {
                Text("Book Event")
            }

            when (state.value) {
                is UiState.Success -> {
                    if ((state.value as UiState.Success<Boolean>).data) {
                        customerDetailsViewModel.showSnackbarMessage("Event booked successfully")
                    }
                }

                is UiState.Error -> {
                    customerDetailsViewModel.showSnackbarMessage((state.value as UiState.Error).errorMessage)
                }

                is UiState.Loading -> {
                    Spacer(Modifier.height(16.dp))
                    CircularProgressIndicator()
                }
            }
        }
    }

}