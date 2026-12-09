package com.bestapp.ticklist.domain.usecase

import com.bestapp.ticklist.domain.model.Category
import com.bestapp.ticklist.domain.model.Priority
import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.domain.repository.ITodoRepository
import com.bestapp.ticklist.domain.util.IdGenerator
import com.bestapp.ticklist.domain.util.TimeProvider

class AddTodoUseCase(
    private val repository: ITodoRepository,
    private val idGenerator: IdGenerator,
    private val timeProvider: TimeProvider
) {
    suspend operator fun invoke(
        title: String,
        description: String,
        category: Category,
        priority: Priority,
        dueDate: Long?
    ) {
        require(title.isNotBlank()) {
            "Task title cannot be empty"
        }

        repository.addTodo(
            Todo(
                id = idGenerator.newId(),
                title = title,
                description = description,
                category = category,
                priority = priority,
                dueDate = dueDate,
                creationDate = timeProvider.nowMillis()
            )
        )
    }
}