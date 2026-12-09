package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository
import com.bestapp.ticklist.domain.util.TimeProvider

class ToggleTodoCompletionUseCase(private val repository: ITodoRepository, private val timeProvider: TimeProvider) {
    suspend operator fun invoke(todo: Todo) {
        val updatedTodo = todo.copy(
            isCompleted = !todo.isCompleted,
            completionDate = timeProvider.nowMillis()
        )

        repository.updateTodo(updatedTodo)
    }
}