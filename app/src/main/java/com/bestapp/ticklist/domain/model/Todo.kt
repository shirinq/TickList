package com.bestapp.ticklist.domain.model

import java.util.UUID

data class Todo(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val category: Category,
    val priority: Priority,
    val description: String = "",
    val dueDate: Long? = null,
    val creationDate: Long = System.currentTimeMillis(),
    val completionDate: Long? = null,
    val isCompleted: Boolean = false
)


/*
class Todo(
    val title: String,
    val category: Category,
    val priority: Priority,
    val description: String = "",
    val dueDate: Long? = null
) {
    @OptIn(ExperimentalUuidApi::class)
    var id: String = Uuid.random().toString()
        private set

    var creationDate: Long = Date().time
        private set
    var completionDate: Long? = null

    var isCompleted: Boolean = false
        set(value) {
            field = value
            completionDate = if (value) {
                System.currentTimeMillis()
            } else {
                null
            }
        }

    private constructor(
        title: String,
        category: Category,
        priority: Priority,
        description: String,
        id: String,
        isCompleted: Boolean,
        completionDate: Long?,
        creationDate: Long,
        dueDate: Long?
    ) : this(title, category, priority, description, dueDate) {
        this.id = id
        this.isCompleted = isCompleted
        this.creationDate = creationDate
        this.completionDate = completionDate
    }

    fun copy(): Todo {
        return Todo(this.title, this.category, this.priority, this.description, this.id, this.isCompleted, this.completionDate, this.creationDate, this.dueDate)
    }
}
*/
