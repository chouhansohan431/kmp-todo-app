package com.demo.todo

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.demo.todo.data.local.TodoLocalDataSource
import com.demo.todo.data.repository.TodoRepositoryImpl
import com.demo.todo.domain.usecase.AddTodoUseCase
import com.demo.todo.domain.usecase.CompleteTodoUseCase
import com.demo.todo.domain.usecase.GetTodosUseCase
import com.demo.todo.presentation.todo.TodoScreen
import com.demo.todo.presentation.todo.TodoViewModel
@Composable
@Preview
fun App() {

    val viewModel = remember {

        val localDataSource = TodoLocalDataSource()

        val repository = TodoRepositoryImpl(
            localDataSource = localDataSource
        )

        val getTodosUseCase = GetTodosUseCase(repository)

        val addTodoUseCase = AddTodoUseCase(repository)

        val completeTodoUseCase = CompleteTodoUseCase(repository)

        TodoViewModel(
            getTodosUseCase = getTodosUseCase,
            addTodoUseCase = addTodoUseCase,
            completeTodoUseCase = completeTodoUseCase
        )
    }

    TodoScreen(
        viewModel = viewModel
    )
}