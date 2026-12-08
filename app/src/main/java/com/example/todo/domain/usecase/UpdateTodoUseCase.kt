package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.ITodoRepository

class UpdateTodoUseCase(private val repository: ITodoRepository) {
    suspend operator fun invoke(todo: Todo) {
        require(todo.title.isNotBlank()) {
            "Task title cannot be empty"
        }

        repository.updateTodo(todo)
    }
}