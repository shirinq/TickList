package com.example.todo.domain.usecase

import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.ITodoRepository

class DeleteTodoUseCase(private val repository: ITodoRepository) {
    suspend operator fun invoke(todo: Todo){
        repository.deleteTodo(todo)
    }
}