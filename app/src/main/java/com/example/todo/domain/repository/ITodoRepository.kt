package com.example.todo.domain.repository

import com.example.todo.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface ITodoRepository {
    fun getTodos(): Flow<List<Todo>>

    fun getTodo(id: String): Flow<Todo?>

    suspend fun addTodo(todo: Todo)

    suspend fun updateTodo(todo: Todo)

    suspend fun deleteTodo(todo: Todo)
}