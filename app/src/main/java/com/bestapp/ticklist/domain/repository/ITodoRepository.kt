package com.bestapp.ticklist.domain.repository

import com.bestapp.ticklist.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface ITodoRepository {
    fun getTodos(): Flow<List<Todo>>

    fun getTodo(id: String): Flow<Todo?>

    suspend fun addTodo(todo: Todo)

    suspend fun updateTodo(todo: Todo)

    suspend fun deleteTodo(todo: Todo)
}