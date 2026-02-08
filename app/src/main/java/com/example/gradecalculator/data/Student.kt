package com.example.gradecalculator.data

class Student constructor(val name: String, val courses: List<Course>) {

    fun averageScore() : Double {
        var totalScore = 0.0
        var numOfCourses = courses.size

        for (course in courses) {
            totalScore += course.score
        }

        return totalScore / numOfCourses
    }
}