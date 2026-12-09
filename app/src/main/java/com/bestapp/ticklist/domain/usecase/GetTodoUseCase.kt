package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodoUseCase(private val repository: ITodoRepository) {
    operator fun invoke(taskId: String): Flow<Todo?>{
        return repository.getTodo(taskId)
    }
}