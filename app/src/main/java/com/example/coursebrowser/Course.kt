package com.example.coursebrowser

data class Course(val code: String, val name: String, val credits: Int)

val courses = listOf(
    Course("LAB101", "Introduction to Kotlin", 3),
    Course("LAB102", "Layouts and views", 3),
    Course("LAB103", "Activity Lifecycle", 2),
    Course("LAB104", "Intents", 2),
    Course("LAB105", "Fragments", 3),
    Course("LAB106", "ViewModel and LiveData", 3),
    Course("LAB107", "RecyclerView", 2),
    Course("LAB108", "Navigation", 2)
)
