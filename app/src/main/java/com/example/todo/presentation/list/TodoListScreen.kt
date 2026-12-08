package com.example.todo.presentation.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
    uiState: TodoListUiState,
    onAddTaskClick: () -> Unit,
    onTaskClick: (String) -> Unit,
    onTodoCheckedChange: (Todo, Boolean) -> Unit
) {
    Scaffold(
        containerColor = BackgroundColor,
        bottomBar = {
            AddTodoButton(onAddTaskClick)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Header()

            ProgressCard(
                completedTasks = uiState.completedCount,
                totalTasks = uiState.totalCount
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Today's tasks",
                    fontSize = 20.sp,
                    color = TextColorBlack
                )

                Text(
                    text = "${uiState.totalCount} tasks",
                    fontSize = 14.sp,
                    color = TextColorGrey
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            when {
                uiState.isLoading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                uiState.errorMessage != null -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = uiState.errorMessage)
                    }
                }

                uiState.todos.isEmpty() -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "No tasks yet. Add your first task!")
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = uiState.todos,
                            key = { todo -> todo.id }
                        ) { todo ->
                            TodoItem(
                                task = todo,
                                onCheckedChange = { isChecked ->
                                    onTodoCheckedChange(todo, isChecked)
                                },
                                onClick = {
                                    onTaskClick(todo.id)
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}