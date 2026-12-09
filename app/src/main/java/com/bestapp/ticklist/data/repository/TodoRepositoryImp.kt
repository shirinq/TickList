package com.bestapp.ticklist.data.repository

import com.bestapp.ticklist.data.local.ITodoDao
import com.bestapp.ticklist.data.mapper.toDomain
import com.bestapp.ticklist.data.mapper.toEntity
import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImp(private val todoDao: ITodoDao) : ITodoRepository {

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
        val updatedRows = todoDao.updateTodo(todo.toEntity())

        check(updatedRows > 0) { "This task no longer exists" }
    }

    override suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo.toEntity())
    }
}