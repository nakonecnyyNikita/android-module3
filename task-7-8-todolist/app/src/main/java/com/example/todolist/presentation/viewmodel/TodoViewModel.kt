package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TodoUiState(
    val isLoading: Boolean = true,
    val todos: List<TodoItem> = emptyList(),
    val error: String? = null
)

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TodoUiState())
    val state: StateFlow<TodoUiState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            runCatching { getTodos() }
                .onSuccess { todos -> _state.update { TodoUiState(isLoading = false, todos = todos) } }
                .onFailure { e ->
                    _state.update { it.copy(isLoading = false, error = e.message ?: "Ошибка загрузки") }
                }
        }
    }

    fun onToggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            runCatching { getTodos() }
                .onSuccess { todos -> _state.update { it.copy(todos = todos) } }
        }
    }

    class Factory(
        private val getTodos: GetTodosUseCase,
        private val toggleTodo: ToggleTodoUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            TodoViewModel(getTodos, toggleTodo) as T
    }
}
