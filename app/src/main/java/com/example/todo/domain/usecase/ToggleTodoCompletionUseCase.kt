package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.ITodoRepository

class ToggleTodoCompletionUseCase(private val repository: ITodoRepository) {
    suspend operator fun invoke(todo: Todo) {
        val updatedTodo = todo.copy(
            isCompleted = !todo.isCompleted,
            completionDate = if (!todo.isCompleted) {
                System.currentTimeMillis()
            } else {
                null
            }
        )

        repository.updateTodo(updatedTodo)
    }
}