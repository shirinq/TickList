package com.bestapp.ticklist.data.local

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Update
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ITodoDao {

    @Query("SELECT * FROM todos ORDER BY creationDate DESC")
    fun observeTodos(): Flow<List<TodoEntity>>

    @Query("SELECT * FROM todos WHERE id = :todoId LIMIT 1")
    fun observeTodoById(todoId: String): Flow<TodoEntity?>

    @Upsert
    suspend fun upsertTodo(todo: TodoEntity)

    @Update
    suspend fun updateTodo(todo: TodoEntity): Int

    @Delete
    suspend fun deleteTodo(todo: TodoEntity)
}
