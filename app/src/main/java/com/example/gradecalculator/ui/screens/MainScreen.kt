package com.example.gradecalculator.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.gradecalculator.data.Course
import com.example.gradecalculator.data.Student
import com.example.gradecalculator.ui.composables.DisplayControls
import com.example.gradecalculator.ui.composables.DisplayGradeList

@Composable
fun MainScreen(modifier: Modifier) {

    // ----- State and instances -----

    // CourseList State
    var courseList = listOf<Course>(
        Course("Math", 95.0),
        Course("English", 91.0),
        Course("Science", 97.0),
        Course("History", 86.0)
    )
    var courseListState by remember { mutableStateOf(courseList) }

    // ----- Context for Toast -----
    var currentContext = LocalContext.current

    // ----- Functions -----

    /**
     * Function that increases the grade for a specific class by 5
     * @param Course course -> course in which the grade is being changed
     * @returns Unit
     */
    fun increaseGrade(course: Course) {
        courseListState = courseListState.map {
            if (it == course) it.copy(score = (it.score + 5.0).coerceAtMost(100.0))
            else it
        }
    }

    /**
     * Function that decreases the grade for a specific class by 5
     * @param Course course -> course in which the grade is being changed
     * @returns Unit
     */
    fun decreaseGrade(course: Course) {
        courseListState = courseListState.map {
            if (it == course) it.copy(score = (it.score - 5.0).coerceAtLeast(0.0))
            else it
        }
    }

    /**
     * Function that adds a sample course
     * @returns Unit
     */
    fun addCourse() {
        var newCourse = Course("Programming", 95.0)
        courseListState = courseListState + newCourse
    }

    /**
     * Function that displays the average grade for a student in a toast
     * @returns Unit
     */
    fun showAverageGrade() {
        val student = Student("Josh", courseListState)
        val average = student.averageScore()

        Toast.makeText(
            currentContext,
            "${student.name}'s Average: ${average}",
            Toast.LENGTH_SHORT
        ).show()
    }

    // ----- Display UI in column -----
    Column(modifier = modifier) {
        DisplayGradeList(courseListState, ::increaseGrade, ::decreaseGrade, modifier = Modifier.weight(1f))
        DisplayControls(::addCourse, ::showAverageGrade)
    }
}