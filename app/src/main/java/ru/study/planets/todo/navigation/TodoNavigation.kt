package ru.study.planets.todo.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import ru.study.planets.todo.data.local.TodoJsonDataSource
import ru.study.planets.todo.data.repository.LocalTodoRepository
import ru.study.planets.todo.domain.usecase.*
import ru.study.planets.todo.presentation.ui.screen.*
import ru.study.planets.todo.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavigation() {
    val context = LocalContext.current.applicationContext
    val model: TodoViewModel = viewModel {
        val repository = LocalTodoRepository(TodoJsonDataSource(context)::getTodos)
        TodoViewModel(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
    }
    val tasks by model.tasks.collectAsState()
    val nav = rememberNavController()
    Surface(Modifier.fillMaxSize()) {
        NavHost(nav, startDestination = "List", modifier = Modifier.safeDrawingPadding()) {
            composable("List") {
                TodoListScreen(tasks, { id -> nav.navigate("Detail/$id") }, model::toggle)
            }
            composable("Detail/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
                val task = tasks.find { it.id == entry.arguments?.getInt("id") }
                if (task != null) TodoDetailScreen(task) { nav.popBackStack() }
            }
        }
    }
}
