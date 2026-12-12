package ru.study.planets.todo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.study.planets.todo.domain.model.TodoItem
import ru.study.planets.todo.domain.usecase.GetTodosUseCase
import ru.study.planets.todo.domain.usecase.ToggleTodoUseCase

class TodoViewModel(private val getTodos: GetTodosUseCase, private val toggleTodo: ToggleTodoUseCase) : ViewModel() {
    private val items = MutableStateFlow<List<TodoItem>>(emptyList())
    val tasks = items.asStateFlow()

    init { viewModelScope.launch { items.value = getTodos() } }

    fun toggle(id: Int) {
        viewModelScope.launch {
            toggleTodo(id)
            items.value = getTodos()
        }
    }
}
