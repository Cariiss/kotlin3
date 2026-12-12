package ru.study.planets.todo.domain.repository

import ru.study.planets.todo.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
