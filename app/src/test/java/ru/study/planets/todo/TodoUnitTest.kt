package ru.study.planets.todo

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import ru.study.planets.todo.data.model.TodoItemDto
import ru.study.planets.todo.data.repository.LocalTodoRepository
import ru.study.planets.todo.domain.usecase.*

class TodoUnitTest {
    private val repository = LocalTodoRepository {
        (1..3).map { TodoItemDto(it, "Задача $it", "Описание", false) }
    }
    private val getTodos = GetTodosUseCase(repository)

    @Test fun getTodosReturnsThreeTasks() = runBlocking {
        assertEquals(3, getTodos().size)
    }

    @Test fun toggleChangesCompletion() = runBlocking {
        val toggle = ToggleTodoUseCase(repository)
        assertFalse(getTodos().first().isCompleted)
        toggle(1)
        assertTrue(getTodos().first().isCompleted)
        toggle(1)
        assertFalse(getTodos().first().isCompleted)
    }
}
