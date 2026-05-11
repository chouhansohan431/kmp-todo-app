package com.demo.todo.data.repository

import com.demo.todo.data.local.TodoLocalDataSource
import com.demo.todo.domain.model.Todo
import com.demo.todo.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val localDataSource: TodoLocalDataSource
) : TodoRepository {

    override suspend fun getTodos(): List<Todo> {

        return localDataSource.getTodos()
    }

    override suspend fun addTodo(title: String) {

        localDataSource.insertTodo(title)
    }

    override suspend fun completeTodo(id: Long) {

        localDataSource.completeTodo(id)
    }
}