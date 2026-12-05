package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodosUseCase(private val repository: ITodoRepository) {
    suspend operator fun invoke(): Flow<List<Todo>> {
        return repository.getTodos()
    }
}