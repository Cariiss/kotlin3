package ru.study.planets.todo.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.study.planets.todo.domain.model.TodoItem
import ru.study.planets.todo.presentation.ui.component.TodoRow

@Composable
fun TodoListScreen(tasks: List<TodoItem>, open: (Int) -> Unit, toggle: (Int) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        item { Text("Список задач", style = MaterialTheme.typography.headlineMedium) }
        items(tasks, key = { it.id }) { task ->
            TodoRow(task, open = { open(task.id) }, toggle = { toggle(task.id) })
            HorizontalDivider()
        }
    }
}
