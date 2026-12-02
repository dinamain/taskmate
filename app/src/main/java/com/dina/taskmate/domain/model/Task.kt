package com.dina.taskmate.domain.model

data class Task(
    val id: Long,
    val title: String,
    val description: String?,
    val priority: Priority,
    val category: Category,
    val dueDate: Long?,
    val isCompleted: Boolean
)