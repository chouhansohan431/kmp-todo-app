package com.demo.todo.domain.usecase

import com.demo.todo.domain.model.Todo
import com.demo.todo.domain.repository.TodoRepository

class GetTodosUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(): List<Todo> {

        return repository.getTodos()
    }
}