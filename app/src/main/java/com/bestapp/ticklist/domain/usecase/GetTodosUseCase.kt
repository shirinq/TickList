package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodosUseCase(private val repository: ITodoRepository) {
    operator fun invoke(): Flow<List<Todo>> {
        return repository.getTodos()
    }
}