package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository

class UpdateTodoUseCase(private val repository: ITodoRepository) {
    suspend operator fun invoke(todo: Todo) {
        require(todo.title.isNotBlank()) {
            "Task title cannot be empty"
        }

        repository.updateTodo(todo)
    }
}