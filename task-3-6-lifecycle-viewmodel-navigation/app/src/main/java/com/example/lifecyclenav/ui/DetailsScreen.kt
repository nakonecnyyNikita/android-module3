package com.example.lifecyclenav.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Задание 5: экран "Details" с информационным текстом. */
@Composable
fun DetailsScreen(onBack: () -> Unit) {
    AppScaffold(title = "Details", onBack = onBack) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Это экран Details. Сюда мы попали с экрана Home через navController.navigate().")
        }
    }
}
