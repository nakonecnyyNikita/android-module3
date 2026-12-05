package com.example.lifecyclenav.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Задание 5: экран "Home" с кнопкой перехода на экран "Details". */
@Composable
fun HomeScreen(
    onOpenDetails: () -> Unit,
    onOpenCounter: () -> Unit,
    onOpenAdaptive: () -> Unit
) {
    AppScaffold(title = "Home") { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Главный экран")
            // Задание 5: переход Home -> Details
            Button(onClick = onOpenDetails, modifier = Modifier.fillMaxWidth()) {
                Text("Перейти на Details")
            }
            // Остальные задания для удобства демонстрации
            OutlinedButton(onClick = onOpenCounter, modifier = Modifier.fillMaxWidth()) {
                Text("Задание 4: счётчик с ViewModel")
            }
            OutlinedButton(onClick = onOpenAdaptive, modifier = Modifier.fillMaxWidth()) {
                Text("Задание 6: адаптивный интерфейс")
            }
        }
    }
}
