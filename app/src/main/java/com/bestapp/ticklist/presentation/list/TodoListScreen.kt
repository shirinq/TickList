package com.bestapp.ticklist.presentation.list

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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bestapp.ticklist.domain.model.Todo
import com.bestapp.ticklist.presentation.components.AppLoading
import com.bestapp.ticklist.presentation.list.components.AddTodoButton
import com.bestapp.ticklist.presentation.list.components.Header
import com.bestapp.ticklist.presentation.list.components.ProgressCard
import com.bestapp.ticklist.presentation.list.components.TodoItem
import com.bestapp.ticklist.presentation.theme.BackgroundColor
import com.bestapp.ticklist.presentation.theme.TextColorBlack
import com.bestapp.ticklist.presentation.theme.TextColorGrey

@Composable
fun TodoListScreen(
    uiState: TodoListUiState,
    onAddTaskClick: () -> Unit,
    onTaskClick: (String) -> Unit,
    onTodoCheckedChange: (Todo, Boolean) -> Unit,
    onClear:()-> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.errorMessage, snackbarHostState) {
        if (uiState.errorMessage != null) {
            snackbarHostState.showSnackbar(uiState.errorMessage)
            onClear()
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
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
                percentage = uiState.percentage,
                progress = uiState.progress,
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

            AppLoading(uiState.isLoading)

            when {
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