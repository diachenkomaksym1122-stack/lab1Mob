package com.example.lab1_2diach

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {
    var labelText by rememberSaveable { mutableStateOf("Welcome to Home!") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = labelText)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { labelText = "Home button clicked!" }) {
            Text("Click me")
        }
    }
}
