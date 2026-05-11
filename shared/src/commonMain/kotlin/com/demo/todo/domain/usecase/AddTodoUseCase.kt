package com.demo.todo.domain.usecase

import com.demo.todo.domain.repository.TodoRepository

class AddTodoUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(title: String) {
        repository.addTodo(title)
    }
}