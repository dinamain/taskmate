package com.dina.taskmate.domain.model

import com.dina.taskmate.core.util.getFilter

sealed interface TaskFilter {
    data object All : TaskFilter
    data object Completed : TaskFilter
    data object Pending : TaskFilter
    data class ByCategory(val category: Category) : TaskFilter
}

fun List<Task>.applyFilter(filter: TaskFilter): List<Task> = filter(getFilter(filter))