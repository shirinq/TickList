package com.example.todo.presentation.todo.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo.domain.model.Category
import com.example.todo.domain.model.Todo
import com.example.todo.presentation.list.components.AddTodoButton
import com.example.todo.presentation.list.components.Header
import com.example.todo.presentation.list.components.ProgressCard
import com.example.todo.presentation.list.components.TodoItem
import com.example.todo.presentation.theme.BackgroundColor
import com.example.todo.presentation.theme.TextColorBlack
import com.example.todo.presentation.theme.TextColorGrey

@Composable
fun TodoListScreen(
    onAddTaskClick: () -> Unit,
    onTaskClick: (String) -> Unit
) {
    val tasks = remember {
        mutableStateListOf(
            Todo(
                id = "1",
                title = "Read a book",
                category = Category.PERSONAL,
                isCompleted = true
            ),
            Todo(
                id = "2",
                title = "Study Kotlin Flow",
                category = Category.EDUCATION,
                isCompleted = false
            ),
            Todo(
                id = "3",
                title = "Go shopping",
                category = Category.PERSONAL,
                isCompleted = false
            ),
            Todo(
                id = "4",
                title = "Finish Todo App UI",
                category = Category.WORK,
                isCompleted = true
            )
        )
    }

    val completedTasks = tasks.count { it.isCompleted }
    val totalTasks = tasks.size

    Scaffold(
        containerColor = BackgroundColor,
        bottomBar = { AddTodoButton(onAddTaskClick) }
    ) { innerPadding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            // Header

            Header()

            // Progress Card

            ProgressCard(completedTasks = completedTasks, totalTasks = totalTasks)

            Spacer(modifier = Modifier.height(24.dp))

            // Today's Tasks Header

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Today's tasks",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextColorBlack
                )

                Text(
                    text = "$totalTasks tasks",
                    fontSize = 14.sp,
                    color = TextColorGrey
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Task List

            LazyColumn {
                items(tasks) { task ->
                    TodoItem(
                        task = task,
                        onCheckedChange = { isChecked ->

                            val index = tasks.indexOfFirst {
                                it.id == task.id
                            }

                            if (index != -1) {
                                tasks[index] = task.copy(
                                    isCompleted = isChecked
                                )
                            }
                        },

                        onClick = { onTaskClick(task.id) }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}