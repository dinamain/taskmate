package com.dina.taskmate.domain.model

sealed interface TaskFilter {

    data object All : TaskFilter

    data object Completed : TaskFilter

    data object Pending : TaskFilter

    data class ByCategory(
        val category: Category
    ) : TaskFilter
}
fun List<Task>.applyFilter(filter: TaskFilter): List<Task> {
    return when (filter) {
        TaskFilter.All -> this

        TaskFilter.Completed -> {
            this.filter { it.isCompleted }
        }

        TaskFilter.Pending -> {
            this.filter { !it.isCompleted }
        }

        is TaskFilter.ByCategory -> {
            this.filter { it.category == filter.category }
        }
    }
}