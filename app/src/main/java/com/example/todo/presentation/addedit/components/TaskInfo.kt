package com.example.todo.presentation.addedit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todo.presentation.components.AppTextField

@Composable
fun TaskTextField(title: String, description: String, setTitle:(txt: String)-> Unit, setDesc:(txt: String)-> Unit){
    Column(){
        AppTextField(value = title, onValueChange = setTitle, label = "Task Title", singleLine = true )
        Spacer(Modifier.height(15.dp))
        AppTextField(value = description, onValueChange = setDesc, label = "Description", placeholder = "Description (optional)" )
    }
}