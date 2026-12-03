
package com.dina.taskmate.domain

import com.dina.taskmate.domain.model.Category
import com.dina.taskmate.domain.model.Priority
import com.dina.taskmate.domain.model.Task
import com.dina.taskmate.domain.model.TaskFilter
import com.dina.taskmate.domain.model.applyFilter
import org.junit.Test

private val sampleTasks = listOf(
    Task(
        id = 1L,
        title = "Learn Kotlin",
        description = "Practice collection operations",
        priority = Priority.HIGH,
        category = Category.STUDY,
        dueDate = 1796256000000L,
        isCompleted = false
    ),
    Task(
        id = 2L,
        title = "Complete API integration",
        description = "Fix Retrofit API calls",
        priority = Priority.HIGH,
        category = Category.WORK,
        dueDate = 1796342400000L,
        isCompleted = false
    ),
    Task(
        id = 3L,
        title = "Go to gym",
        description = null,
        priority = Priority.MEDIUM,
        category = Category.HEALTH,
        dueDate = null,
        isCompleted = true
    ),
    Task(
        id = 4L,
        title = "Buy groceries",
        description = "Buy fruits and vegetables",
        priority = Priority.LOW,
        category = Category.PERSONAL,
        dueDate = null,
        isCompleted = true
    ),
    Task(
        id = 5L,
        title = "Read Android documentation",
        description = null,
        priority = Priority.MEDIUM,
        category = Category.STUDY,
        dueDate = 1796428800000L,
        isCompleted = false
    ),
    Task(
        id = 6L,
        title = "Attend team meeting",
        description = "Discuss project progress",
        priority = Priority.HIGH,
        category = Category.WORK,
        dueDate = null,
        isCompleted = true
    ),
    Task(
        id = 7L,
        title = "Clean workspace",
        description = null,
        priority = Priority.LOW,
        category = Category.PERSONAL,
        dueDate = null,
        isCompleted = false
    ),
    Task(
        id = 8L,
        title = "Prepare healthy meals",
        description = "Meal preparation for the week",
        priority = Priority.MEDIUM,
        category = Category.HEALTH,
        dueDate = 1796515200000L,
        isCompleted = false
    ),
    Task(
        id = 9L,
        title = "Update project README",
        description = null,
        priority = Priority.LOW,
        category = Category.OTHER,
        dueDate = null,
        isCompleted = true
    ),
    Task(
        id = 10L,
        title = "Practice sealed classes",
        description = "Revise Kotlin sealed types",
        priority = Priority.HIGH,
        category = Category.STUDY,
        dueDate = 1796601600000L,
        isCompleted = false
    )
)


class TaskPractice {

    @Test
    fun groupTasksByCategory() {
        val groupedTasks = sampleTasks.groupBy { it.category }

        groupedTasks.forEach { (category, tasks) ->
            println("$category: ${tasks.size}")
        }
    }

    @Test
    fun countCompletedAndPendingTasks() {
        val completedCount = sampleTasks.count { it.isCompleted }
        val pendingCount = sampleTasks.count { !it.isCompleted }

        println("Completed: $completedCount")
        println("Pending: $pendingCount")

        val (completedTasks, pendingTasks) = sampleTasks.partition {
            it.isCompleted
        }

        println("Completed task list: ${completedTasks.size}")
        println("Pending task list: ${pendingTasks.size}")
    }

    @Test
    fun getPendingHighPriorityTaskTitles() {
        val pendingHigh = sampleTasks
            .filter {
                it.priority == Priority.HIGH && !it.isCompleted
            }
            .map {
                it.title
            }

        println("Pending high-priority tasks: $pendingHigh")
    }

    @Test
    fun testApplyFilter() {

        val allTasks = sampleTasks.applyFilter(TaskFilter.All)

        val completedTasks = sampleTasks.applyFilter(TaskFilter.Completed)

        val pendingTasks = sampleTasks.applyFilter(TaskFilter.Pending)

        val studyTasks = sampleTasks.applyFilter(
            TaskFilter.ByCategory(Category.STUDY)
        )

        println("All tasks: ${allTasks.size}")
        println("Completed tasks: ${completedTasks.size}")
        println("Pending tasks: ${pendingTasks.size}")
        println("Study tasks: ${studyTasks.size}")

        println("\nPending tasks:")
        pendingTasks.forEach {
            println(it.title)
        }

        println("\nStudy tasks:")
        studyTasks.forEach {
            println(it.title)
        }
    }
}
