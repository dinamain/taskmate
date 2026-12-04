package com.dina.taskmate.core.util

import com.dina.taskmate.domain.model.Task
import com.dina.taskmate.domain.model.TaskFilter
import com.dina.taskmate.domain.model.Priority

fun filterTasks(
    tasks: List<Task>,
    condition: (Task) -> Boolean
): List<Task> = tasks.filter(condition)


fun getFilter(filter: TaskFilter): (Task) -> Boolean =
    when (filter) {
        TaskFilter.All -> { _ -> true }

        TaskFilter.Completed -> { task ->
            task.isCompleted
        }

        TaskFilter.Pending -> { task ->
            !task.isCompleted
        }

        is TaskFilter.ByCategory -> { task ->
            task.category == filter.category
        }
    }


fun getPriorityChecker(priority: Priority): (Task) -> Boolean =
    { task ->
        task.priority == priority
    }