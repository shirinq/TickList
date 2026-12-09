package com.bestapp.ticklist.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.bestapp.ticklist.TodoApplication
import com.bestapp.ticklist.domain.model.Category
import com.bestapp.ticklist.domain.model.Priority
import com.bestapp.ticklist.presentation.addedit.AddEditTaskScreen
import com.bestapp.ticklist.presentation.addedit.AddEditTodoViewModel
import com.bestapp.ticklist.presentation.list.TodoListScreen
import com.bestapp.ticklist.presentation.list.TodoListViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = TodoList
    ) {

        composable<TodoList> {

            // Get the application-wide dependency container
            val context = LocalContext.current
            val app = context.applicationContext as TodoApplication

            // Create the ViewModel factory
            val factory = remember(app) {
                app.appContainer.createTodoListViewModelFactory()
            }

            // Obtain the ViewModel
            val todoListViewModel: TodoListViewModel = viewModel(
                factory = factory
            )

            // Observe the ViewModel state
            val uiState by todoListViewModel.uiState.collectAsStateWithLifecycle()

            TodoListScreen(
                uiState = uiState,

                onAddTaskClick = {
                    navController.navigate(
                        AddEditTask(taskId = null)
                    )
                },

                onTaskClick = { taskId ->
                    navController.navigate(
                        AddEditTask(taskId = taskId)
                    )
                },

                onTodoCheckedChange = { todo, isChecked ->
                    if (todo.isCompleted != isChecked) {
                        todoListViewModel.toggleTodoCompletion(todo)
                    }
                },
                onClear={
                    todoListViewModel.clearError()
                },
            )
        }

        composable<AddEditTask> { backStackEntry ->

            val taskId = backStackEntry
                .toRoute<AddEditTask>()
                .taskId

            val context = LocalContext.current
            val app = context.applicationContext as TodoApplication

            // Create the ViewModel factory
            val factory = remember(app) {
                app.appContainer.createAddEditTodoViewModelFactory()
            }

            // Obtain the ViewModel
            val addEditTodoViewModel: AddEditTodoViewModel = viewModel(
                factory = factory
            )

            LaunchedEffect(taskId) {
                if (taskId != null) {
                    addEditTodoViewModel.getTodo(taskId)
                }
            }

            // Observe the ViewModel state
            val uiState by addEditTodoViewModel.uiState.collectAsStateWithLifecycle()

            AddEditTaskScreen(
                uiState = uiState,
                taskId = taskId,
                onClear={
                    addEditTodoViewModel.clearError()
                },
                onSaveClick = { taskId: String?,
                                title: String,
                                description: String,
                                category: Category,
                                priority: Priority,
                                dueDate: Long? ->

                    addEditTodoViewModel.saveTodo(
                        taskId,
                        title,
                        description,
                        category,
                        priority,
                        dueDate
                    )
                },
                onDeleteClick = {
                    addEditTodoViewModel.deleteTodo()
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}