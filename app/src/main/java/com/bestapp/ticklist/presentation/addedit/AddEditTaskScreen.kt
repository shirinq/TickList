package com.bestapp.ticklist.presentation.addedit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bestapp.ticklist.R
import com.bestapp.ticklist.domain.model.Category
import com.bestapp.ticklist.domain.model.Priority
import com.bestapp.ticklist.presentation.addedit.components.CategorySelector
import com.bestapp.ticklist.presentation.addedit.components.PrioritySelector
import com.bestapp.ticklist.presentation.addedit.components.TaskBasicInfo
import com.bestapp.ticklist.presentation.components.AppLoading
import com.bestapp.ticklist.presentation.theme.BackgroundColor
import com.bestapp.ticklist.presentation.theme.TextColorDark
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun AddEditTaskScreen(
    uiState: AddEditTodoUiState,
    taskId: String?,
    onClear: () -> Unit,
    onSaveClick: (
        String?,
        String,
        String,
        Category,
        Priority,
        Long?
    ) -> Unit,
    onDeleteClick: () -> Unit,
    onBackClick: () -> Unit,
) {

    var title by rememberSaveable {
        mutableStateOf("")
    }

    var description by rememberSaveable {
        mutableStateOf("")
    }

    var selectedCategory by rememberSaveable {
        mutableStateOf(Category.PERSONAL)
    }

    var selectedPriority by rememberSaveable {
        mutableStateOf(Priority.MEDIUM)
    }

    var dueDateMillis by rememberSaveable {
        mutableStateOf<Long?>(null)
    }

    var showDatePicker by rememberSaveable {
        mutableStateOf(false)
    }

    var titleError by rememberSaveable {
        mutableStateOf(false)
    }

    val snackbarHostState = remember { SnackbarHostState() }

    val datePickerState = rememberDatePickerState()

    val dateFormatter = remember {
        SimpleDateFormat(
            "EEEE, MMMM d, yyyy",
            Locale.getDefault()
        ).apply {
            timeZone = java.util.TimeZone.getTimeZone("UTC")
        }
    }

    val formattedDate = dueDateMillis?.let {
        dateFormatter.format(Date(it))
    } ?: "Select due date"

    val handleSave = {
        onSaveClick(
            taskId,
            title.trim(),
            description.trim(),
            selectedCategory,
            selectedPriority,
            dueDateMillis
        )
    }

    val scrollState = rememberScrollState()

    var formInitialized by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(uiState.todo) {
        val todo = uiState.todo
        if (todo != null && !formInitialized) {
            title = todo.title
            description = todo.description
            selectedCategory = todo.category
            selectedPriority = todo.priority
            dueDateMillis = todo.dueDate
            formInitialized = true
        }

    }

    LaunchedEffect(uiState.isDeleted, uiState.isSaved) {
        if (uiState.isDeleted or uiState.isSaved)
            onBackClick()
    }

    LaunchedEffect(uiState.isTaskNotFound, uiState.errorMessage, snackbarHostState) {
        val message = uiState.errorMessage
            ?: if (uiState.isTaskNotFound) "No task has been found!" else null

        if (message != null) {
            snackbarHostState.showSnackbar(message)
            onClear()
        }
    }

    val actionsDisabled = uiState.isLoading ||
            (!taskId.isNullOrBlank() && uiState.todo == null)

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        containerColor = BackgroundColor,
        topBar = { TopBar(taskId = taskId, onBackClick) },
        bottomBar = {
            BottomBar(
                taskId = uiState.todo?.id,
                title,
                isLoading = actionsDisabled,
                setTitleError = { titleError = it },
                onSaveClick = handleSave,
                onDeleteClick = onDeleteClick
            )
        }) { innerPadding ->

        Box {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
                    .imePadding()
                    .verticalScroll(scrollState)
            ) {
                TaskBasicInfo(
                    title = title,
                    description = description,
                    setTitle = { title = it; titleError = false },
                    setDesc = { description = it },
                    titleError = titleError
                )

                // Category

                Spacer(modifier = Modifier.height(16.dp))

                CategorySelector(
                    selectedCategory = selectedCategory,
                    onCategorySelected = {
                        selectedCategory = it
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Priority

                PrioritySelector(
                    selectedPriority = selectedPriority,
                    onPrioritySelected = {
                        selectedPriority = it
                    }
                )


                Spacer(modifier = Modifier.height(16.dp))

                // Due date

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Due date",
                        style = MaterialTheme.typography.titleMedium
                    )

                    OutlinedButton(
                        onClick = {
                            datePickerState.selectedDateMillis = dueDateMillis
                            showDatePicker = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(formattedDate)
                    }

                    TextButton(
                        onClick = {
                            dueDateMillis = null
                        }
                    ) {
                        Text("Remove due date")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            AppLoading(uiState.isLoading)
        }
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        dueDateMillis = datePickerState.selectedDateMillis
                        showDatePicker = false
                    }
                ) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(taskId: String?, onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            if (taskId.isNullOrBlank())
                Text("Create New Task")
            else
                Text("Task Detail")
        },
        navigationIcon = {
            TextButton(onClick = onBackClick) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back_24dp),
                    contentDescription = "back"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BackgroundColor
        )
    )
}

@Composable
fun BottomBar(
    taskId: String?,
    title: String,
    setTitleError: (Boolean) -> Unit,
    isLoading: Boolean = false,
    onSaveClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Surface(color = BackgroundColor) {
        Row(modifier = Modifier.padding(24.dp)) {
            Button(
                enabled = !isLoading,
                onClick = {
                    if (title.isBlank()) {
                        setTitleError(true)
                    } else {
                        onSaveClick()
                    }
                },
                modifier = Modifier
                    .weight(1.5f)
                    .height(56.dp),
                shape = MaterialTheme.shapes.extraLarge,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TextColorDark
                )
            ) {
                Text(
                    text = "Save Task",
                    fontSize = 18.sp
                )
            }

            if (!taskId.isNullOrBlank()) {
                Button(
                    enabled = !isLoading,
                    onClick = {
                        onDeleteClick()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text(
                        text = "Delete",
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}