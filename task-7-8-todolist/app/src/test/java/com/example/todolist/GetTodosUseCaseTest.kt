package com.example.todolist

import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetTodosUseCaseTest {

    // Тест 1: GetTodosUseCase возвращает 3 задачи
    @Test
    fun invoke_returnsThreeTodos() = runTest {
        val useCase = GetTodosUseCase(TodoRepositoryImpl(FakeTodoDataSource()))

        val todos = useCase()

        assertEquals(3, todos.size)
        assertEquals(listOf(1, 2, 3), todos.map { it.id })
    }
}
