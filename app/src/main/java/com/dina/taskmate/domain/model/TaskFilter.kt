package com.dina.taskmate.domain.model

sealed interface TaskFilter {

    data object All : TaskFilter

    data object Completed : TaskFilter

    data object Pending : TaskFilter

    data class ByCategory(
        val category: Category
    ) : TaskFilter
}