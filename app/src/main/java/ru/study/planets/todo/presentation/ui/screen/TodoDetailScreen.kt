package ru.study.planets.todo.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.study.planets.todo.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem, back: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(task.title, style = MaterialTheme.typography.headlineMedium)
        Text(task.description)
        Text(if (task.isCompleted) "Выполнена" else "Не выполнена")
        Button(onClick = back) { Text("Назад") }
    }
}
