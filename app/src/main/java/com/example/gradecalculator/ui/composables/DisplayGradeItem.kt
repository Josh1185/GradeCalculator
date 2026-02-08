package com.example.gradecalculator.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gradecalculator.data.Course

@Composable
fun DisplayGradeItem(
    course: Course,
    onIncrease: (Course) -> Unit,
    onDecrease: (Course) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        shape = RoundedCornerShape(10.dp),
        shadowElevation = 8.dp
    ) {
        Row (
            modifier = Modifier.padding(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DisplayHeading("${course.name} ${course.score}")
            Button( onClick = { onIncrease(course) } ) { Text("+") }
            Button( onClick = { onDecrease(course) } ) { Text("-") }
        }
    }
}