package com.demo.todo.presentation.todo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.demo.todo.domain.usecase.AddTodoUseCase
import com.demo.todo.domain.usecase.CompleteTodoUseCase
import com.demo.todo.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val completeTodoUseCase: CompleteTodoUseCase
) {

    private val scope = CoroutineScope(
        Dispatchers.Main + SupervisorJob()
    )

    var state by mutableStateOf(TodoState())
        private set

    init {
        loadTodos()
    }

    private fun loadTodos() {

        scope.launch {

            val todos = getTodosUseCase()

            state = TodoState(
                todos = todos
            )
        }
    }

    fun addTodo(title: String) {

        scope.launch {

            addTodoUseCase(title)

            loadTodos()
        }
    }

    fun completeTodo(id: Long) {

        scope.launch {

            completeTodoUseCase(id)

            loadTodos()
        }
    }
}