package com.example.todo.presentation.list.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date

@Composable
fun Header(){
    fun getDate(): String{
        val formatter = SimpleDateFormat("EEEE, LLLL d")
        return formatter.format(Date())
    }

    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        Text(text = "My Tasks", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text = getDate(), fontSize = 14.sp, color= Color.Gray)
    }
}

@Preview
@Composable
fun PreHeader(){
    Header()
}