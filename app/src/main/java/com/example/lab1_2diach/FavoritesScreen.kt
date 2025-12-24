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
fun FavoritesScreen() {
    var labelText by rememberSaveable { mutableStateOf("Your Favorites") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text(text = labelText)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { labelText = "Favorites updated!" }) {
            Text("Update Label")
        }
    }
}
