package ru.study.planets.todo.data.repository

import ru.study.planets.todo.data.model.TodoItemDto
import ru.study.planets.todo.domain.model.TodoItem
import ru.study.planets.todo.domain.repository.TodoRepository

class LocalTodoRepository(load: () -> List<TodoItemDto>) : TodoRepository {
    private val tasks by lazy {
        load().map { TodoItem(it.id, it.title, it.description, it.isCompleted) }.toMutableList()
    }

    override suspend fun getTodos() = tasks.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index >= 0) {
            val task = tasks[index]
            tasks[index] = task.copy(isCompleted = !task.isCompleted)
        }
    }
}
