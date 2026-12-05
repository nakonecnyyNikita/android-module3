package com.example.todolist

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.TodoItemDto

/** Тестовый источник данных с теми же тремя задачами, что и в todos.json. */
class FakeTodoDataSource : TodoDataSource {
    override fun getTodos(): List<TodoItemDto> = listOf(
        TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )
}
