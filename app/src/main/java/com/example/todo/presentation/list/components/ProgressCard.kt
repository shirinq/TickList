package com.example.todo.presentation.list.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo.presentation.theme.BackgroundColor
import com.example.todo.presentation.theme.LinearTrackColor
import com.example.todo.presentation.theme.Primary
import com.example.todo.presentation.theme.ProgressBackgroundColor
import com.example.todo.presentation.theme.Secondary
import com.example.todo.presentation.theme.TextColorDark
import com.example.todo.presentation.theme.TextColorLight

@Composable
fun ProgressCard(completedTasks: Int, totalTasks: Int) {
    val percentage = if (totalTasks == 0) {
        0
    } else {
        (completedTasks * 100) / totalTasks
    }

    val progress = if (totalTasks == 0) {
        0f
    } else {
        completedTasks.toFloat() / totalTasks
    }

    Column(
        modifier = Modifier
            .background(ProgressBackgroundColor, shape = RoundedCornerShape(20.dp))
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Text(text = "YOUR PROGRESS", color = Primary, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = "$completedTasks of $totalTasks",
                fontSize = 16.sp,
                color = TextColorDark,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$percentage%",
                fontSize = 14.sp,
                color = TextColorLight,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(5.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(7.dp),
            trackColor = LinearTrackColor,
            color = Secondary,
            gapSize = 0.dp,
            drawStopIndicator = {}
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = when {
                totalTasks == 0 -> "Ready to plan your day?"
                completedTasks == totalTasks -> "Amazing! All tasks completed."
                else -> "Keep going! You're doing great."
            }, color = Color.Gray, fontSize = 12.sp
        )
    }
}