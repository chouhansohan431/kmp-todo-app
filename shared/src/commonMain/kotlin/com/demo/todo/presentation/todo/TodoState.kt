package com.demo.todo.presentation.todo

import com.demo.todo.domain.model.Todo

data class TodoState(
    val todos: List<Todo> = emptyList()
)