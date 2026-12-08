package com.example.todo.data.mapper

import com.example.todo.data.local.TodoEntity
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Priority
import com.example.todo.domain.model.Todo

fun TodoEntity.toDomain(): Todo {
    return Todo(
        id = id,
        title = title,
        category = Category.valueOf(category),
        priority = Priority.valueOf(priority),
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
