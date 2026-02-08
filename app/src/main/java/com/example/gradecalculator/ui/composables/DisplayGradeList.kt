package com.example.gradecalculator.ui.composables

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.gradecalculator.data.Course

@Composable
fun DisplayGradeList(
    courses: List<Course>,
    onIncrease: (Course) -> Unit,
    onDecrease: (Course) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(courses) { course ->
            DisplayGradeItem(course, onIncrease, onDecrease)
        }
    }
}