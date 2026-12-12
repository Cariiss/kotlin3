package ru.study.planets.todo.data.local

import android.content.Context
import com.google.gson.Gson
import ru.study.planets.todo.data.model.TodoItemDto

class TodoJsonDataSource(private val context: Context) {
    fun getTodos(): List<TodoItemDto> = context.assets.open("todos.json").bufferedReader().use {
        Gson().fromJson(it, Array<TodoItemDto>::class.java).toList()
    }
}
