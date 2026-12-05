package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.navigation.AppNavigation
import com.example.todolist.presentation.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {

    // Ручная сборка зависимостей (композиция графа объектов)
    private val viewModel: TodoViewModel by viewModels {
        val repository = TodoRepositoryImpl(TodoJsonDataSource(applicationContext))
        TodoViewModel.Factory(
            getTodos = GetTodosUseCase(repository),
            toggleTodo = ToggleTodoUseCase(repository)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}
