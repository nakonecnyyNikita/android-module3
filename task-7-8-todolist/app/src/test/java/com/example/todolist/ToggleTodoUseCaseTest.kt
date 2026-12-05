package com.example.todolist

import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ToggleTodoUseCaseTest {

    // Тест 2: toggleTodo меняет isCompleted
    @Test
    fun toggle_changesIsCompleted() = runTest {
        val repository = TodoRepositoryImpl(FakeTodoDataSource())
        val getTodos = GetTodosUseCase(repository)
        val toggleTodo = ToggleTodoUseCase(repository)

        // задача 1 изначально не выполнена
        assertFalse(getTodos().first { it.id == 1 }.isCompleted)

        toggleTodo(1)
        assertTrue(getTodos().first { it.id == 1 }.isCompleted)

        toggleTodo(1)
        assertFalse(getTodos().first { it.id == 1 }.isCompleted)
    }

    @Test
    fun toggle_doesNotAffectOtherTodos() = runTest {
        val repository = TodoRepositoryImpl(FakeTodoDataSource())

        ToggleTodoUseCase(repository)(1)

        val todos = GetTodosUseCase(repository)()
        assertTrue(todos.first { it.id == 2 }.isCompleted)
        assertFalse(todos.first { it.id == 3 }.isCompleted)
    }
}
