package com.example.lifecyclenav.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

/** Задание 4: экран со счётчиком, состояние которого хранится во ViewModel. */
@Composable
fun CounterScreen(
    onBack: () -> Unit,
    viewModel: CounterViewModel = viewModel()
) {
    AppScaffold(title = "Счётчик", onBack = onBack) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Значение: ${viewModel.count}",
                style = MaterialTheme.typography.headlineMedium
            )
            Button(onClick = viewModel::increment) {
                Text("Увеличить")
            }
        }
    }
}
