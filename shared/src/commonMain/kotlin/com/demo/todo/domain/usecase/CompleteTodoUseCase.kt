package com.demo.todo.domain.usecase

import com.demo.todo.domain.repository.TodoRepository

class CompleteTodoUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(id: Long) {
        repository.completeTodo(id)
    }
}