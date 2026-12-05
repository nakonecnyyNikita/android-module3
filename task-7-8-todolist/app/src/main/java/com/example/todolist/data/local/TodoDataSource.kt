package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto

/** Источник данных о задачах (позволяет подменять его в тестах). */
interface TodoDataSource {
    fun getTodos(): List<TodoItemDto>
}
