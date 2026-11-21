package com.example.todopal.model

data class Task(
    val name: String,
    val importance: Importance,
    val description: String,
    val isCompleted: Boolean = false
)

enum class Importance{
    LOW,MEDIUM,HIGH
}
