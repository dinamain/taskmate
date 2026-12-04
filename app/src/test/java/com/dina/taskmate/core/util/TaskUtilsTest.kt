package com.dina.taskmate.core.util

import com.dina.taskmate.domain.model.Category
import com.dina.taskmate.domain.model.Priority
import com.dina.taskmate.domain.model.Task
import com.dina.taskmate.domain.model.TaskFilter
import org.junit.Assert.assertEquals
import org.junit.Test

class TaskUtilsTest {

    private val tasks = listOf(
        Task(1L, "A", null, Priority.HIGH, Category.WORK, null, isCompleted = true),
        Task(2L, "B", null, Priority.LOW, Category.STUDY, null, isCompleted = false),
        Task(3L, "C", null, Priority.HIGH, Category.STUDY, null, isCompleted = false)
    )

    @Test
    fun `getFilter Completed keeps only completed tasks`() {
        val result = tasks.filter(getFilter(TaskFilter.Completed))

        assertEquals(listOf(1L), result.map { it.id })
    }

    @Test
    fun `getFilter ByCategory keeps only that category`() {
        val result = tasks.filter(
            getFilter(TaskFilter.ByCategory(Category.STUDY))
        )

        assertEquals(listOf(2L, 3L), result.map { it.id })
    }

    @Test
    fun `filterTasks with high priority condition`() {
        val result = filterTasks(tasks) {
            it.priority == Priority.HIGH
        }

        assertEquals(listOf(1L, 3L), result.map { it.id })
    }

    @Test
    fun `filterTasks on empty list returns empty list`() {
        val result = filterTasks(emptyList<Task>()) {
            true
        }

        assertEquals(emptyList<Task>(), result)
    }
}