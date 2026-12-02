package com.dina.taskmate.practice

import org.junit.Test

data class Student(
    val id: Int,
    val name: String,
    val marks: Int,
    val email: String?
)

fun grade(marks: Int): String = when {
    marks >= 90 -> "A"
    marks >= 75 -> "B"
    marks >= 60 -> "C"
    else -> "F"
}

class StudentPractice {

    private val students = listOf(
        Student(1, "Ananya", 95, "ananya@gmail.com"),
        Student(2, "Rahul", 82, null),
        Student(3, "Meera", 67, "meera@gmail.com"),
        Student(4, "Arjun", 45, null),
        Student(5, "Diya", 91, "diya@gmail.com"),
        Student(6, "Vikram", 74, null),
        Student(7, "Priya", 88, "priya@gmail.com"),
        Student(8, "Kiran", 56, null),
        Student(9, "Neha", 79, "neha@gmail.com"),
        Student(10, "Aditya", 98, "aditya@gmail.com")
    )

    @Test
    fun run() {
        students.groupBy { grade(it.marks) }
            .forEach { (grade, studentsInGrade) ->
                println("Grade $grade: ${studentsInGrade.joinToString { it.name }}")
            }

        val average = students.map { it.marks }.average()
        println("Average marks:${average}")

        students.forEach { student ->
            println("${student.name}: ${student.email ?: "Not available"}")
        }
    }
}