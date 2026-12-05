package com.example.todo.presentation.addedit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.todo.presentation.theme.BackgroundColor

@Composable
fun AddEditTaskScreen(){
    Scaffold(
        containerColor = BackgroundColor,
        topBar = { Button(onClick = {}) { Text(text = "Save") } }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

        }
    }
}