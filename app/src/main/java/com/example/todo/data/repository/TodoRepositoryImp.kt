package com.example.todo.data.repository

import com.example.todo.data.local.ITodoDao
import com.example.todo.data.mapper.toDomain
import com.example.todo.data.mapper.toEntity
import com.example.todo.domain.model.Todo
import com.example.todo.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImp(private val todoDao: ITodoDao): ITodoRepository {

    override fun getTodos(): Flow<List<Todo>> {
        return todoDao.observeTodos().map { entities ->
                entities.map { it.toDomain() }
            }
    }

    override fun getTodo(id: String): Flow<Todo?> {
        return todoDao.observeTodoById(todoId = id).map { it?.toDomain() }
    }

    override suspend fun addTodo(todo: Todo) {
        todoDao.upsertTodo(todo.toEntity())
    }

    override suspend fun updateTodo(todo: Todo) {
        todoDao.upsertTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo.toEntity())
    }
}