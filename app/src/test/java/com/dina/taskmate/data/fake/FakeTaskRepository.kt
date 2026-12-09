
package com.dina.taskmate.data.fake

import com.dina.taskmate.domain.model.Task
import com.dina.taskmate.domain.model.Priority
import com.dina.taskmate.domain.model.Category
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeTaskRepositoryTest {

    private val repository = FakeTaskRepository()

    private val task1 = Task(
        id = 1L,
        title = "Learn Kotlin",
        description = "Study coroutines",
        priority = Priority.HIGH,
        category = Category.WORK,
        dueDate = null,
        isCompleted = false
    )

    private val task2 = Task(
        id = 2L,
        title = "Learn Android",
        description = "Study Jetpack Compose",
        priority = Priority.MEDIUM,
        category = Category.PERSONAL,
        dueDate = null,
        isCompleted = false
    )

    @Test
    fun `getTasks returns empty list initially`() = runTest {
        val result = repository.getTasks()

        assertTrue(result.isEmpty())
    }

    @Test
    fun `addTask then getTasks returns the added task`() = runTest {
        repository.addTask(task1)

        val result = repository.getTasks()

        assertEquals(listOf(1L), result.map { it.id })
    }

    @Test
    fun `deleteTask removes only that task`() = runTest {
        repository.addTask(task1)
        repository.addTask(task2)

        repository.deleteTask(1L)

        val result = repository.getTasks()

        assertEquals(listOf(2L), result.map { it.id })
    }

    @Test
    fun `deleteTask with unknown id does nothing`() = runTest {
        repository.addTask(task1)

        repository.deleteTask(999L)

        val result = repository.getTasks()

        assertEquals(listOf(1L), result.map { it.id })
    }
}
