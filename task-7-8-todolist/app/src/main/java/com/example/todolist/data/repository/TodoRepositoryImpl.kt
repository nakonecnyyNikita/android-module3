package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.toDomain
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Репозиторий-заглушка: один раз читает задачи из источника данных (JSON),
 * дальше хранит их в памяти. Отметка «выполнено» меняется только локально.
 */
class TodoRepositoryImpl(
    private val dataSource: TodoDataSource
) : TodoRepository {

    private val mutex = Mutex()
    private var cache: MutableList<TodoItem>? = null

    private suspend fun loadIfNeeded(): MutableList<TodoItem> {
        return cache ?: withContext(Dispatchers.IO) {
            dataSource.getTodos().map { it.toDomain() }.toMutableList()
        }.also { cache = it }
    }

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        loadIfNeeded().toList()
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            val list = loadIfNeeded()
            val index = list.indexOfFirst { it.id == id }
            if (index >= 0) {
                val item = list[index]
                list[index] = item.copy(isCompleted = !item.isCompleted)
            }
        }
    }
}
