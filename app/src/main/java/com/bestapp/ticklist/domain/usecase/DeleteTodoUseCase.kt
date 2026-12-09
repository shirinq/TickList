package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository

class DeleteTodoUseCase(private val repository: ITodoRepository) {
    suspend operator fun invoke(todo: Todo){
        repository.deleteTodo(todo)
    }
}