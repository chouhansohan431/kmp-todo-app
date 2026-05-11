package com.demo.todo.data.local

import com.demo.todo.domain.model.Todo

class TodoLocalDataSource {

    private val todoList = mutableListOf(

        Todo(
            id = 1,
            title = "Read Document",
            isCompleted = false
        ),

        Todo(
            id = 2,
            title = "Build Todo App",
            isCompleted = false
        )
    )

    suspend fun getTodos(): List<Todo> {

        return todoList.toList()
    }

    suspend fun insertTodo(title: String) {

        todoList.add(

            Todo(
                id = todoList.size.toLong() + 1,
                title = title,
                isCompleted = false
            )
        )
    }

    suspend fun completeTodo(id: Long) {

        val index = todoList.indexOfFirst {
            it.id == id
        }

        if (index != -1) {

            val oldTodo = todoList[index]

            todoList[index] = oldTodo.copy(
                isCompleted = true
            )
        }
    }
}