package ru.study.planets.todo.domain.usecase

import ru.study.planets.todo.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke() = repository.getTodos()
}
