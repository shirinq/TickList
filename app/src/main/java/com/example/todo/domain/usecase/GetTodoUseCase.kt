package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodoUseCase(private val repository: ITodoRepository) {
    operator fun invoke(taskId: String): Flow<Todo?>{
        return repository.getTodo(taskId)
    }
}