package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.DevToolTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel = viewModel()
) {
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()
    HomeContent(
        uiState = uiState,
        onNameChange = homeViewModel::onNameChange,
        onSayHiClick = homeViewModel::onSayHiClick,
        modifier = modifier
    )
}

@Composable
fun HomeContent(
    uiState: HomeUiState,
    onNameChange: (String) -> Unit,
    onSayHiClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Hi there.", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.name,
            onValueChange = onNameChange,
            label = { Text("type your name.") },
            singleLine = true
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = onSayHiClick) {
            Text("say hi")
        }
        if (uiState.greeting.isNotEmpty()) {
            Spacer(Modifier.height(16.dp))
            Text(uiState.greeting, style = MaterialTheme.typography.titleSmall, color = Color.Red)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    DevToolTheme {
        HomeContent(
            uiState = HomeUiState(name = "Android", greeting = "hello. Android！"),
            onNameChange = {},
            onSayHiClick = {}
        )
    }
}
