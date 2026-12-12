package ru.study.planets.todo.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import ru.study.planets.todo.domain.model.TodoItem

@Composable
fun TodoRow(task: TodoItem, open: () -> Unit, toggle: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = open).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = task.isCompleted, onCheckedChange = { toggle() },
            modifier = Modifier.semantics { contentDescription = "Статус: " + task.title })
        Text(task.title, style = MaterialTheme.typography.titleMedium)
    }
}
