package com.bestapp.ticklist.data.mapper

import com.bestapp.ticklist.data.local.TodoEntity
import com.bestapp.ticklist.domain.model.Category
import com.bestapp.ticklist.domain.model.Priority
import com.bestapp.ticklist.domain.model.Todo

fun TodoEntity.toDomain(): Todo {
    return Todo(
        id = id,
        title = title,
        category = Category.entries.firstOrNull { it.name == category }
            ?: Category.PERSONAL,
        priority = Priority.entries.firstOrNull { it.name == priority }
            ?: Priority.MEDIUM,
        description = description,
        dueDate = dueDate,
        creationDate = creationDate,
        completionDate = completionDate,
        isCompleted = isCompleted
    )
}

fun Todo.toEntity(): TodoEntity {
    return TodoEntity(
        id = id,
        title = title,
        category = category.name,
        priority = priority.name,
        description = description,
        dueDate = dueDate,
        creationDate = creationDate,
        completionDate = completionDate,
        isCompleted = isCompleted
    )
}
