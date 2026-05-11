package com.demo.todo.domain.repository

import com.demo.todo.domain.model.Todo

interface TodoRepository {

    suspend fun getTodos(): List<Todo>

    suspend fun addTodo(title: String)

    suspend fun completeTodo(id: Long)
}