package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository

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