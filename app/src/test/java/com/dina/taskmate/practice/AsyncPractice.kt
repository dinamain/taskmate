
package com.dina.taskmate.practice

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
class AsyncPractice {

    suspend fun loadStats(): Int {
        delay(1000)
        return 5
    }

    suspend fun loadTodayTasks(): List<String> {
        delay(1000)
        return listOf("Learn Kotlin", "Practice Coroutines")
    }

    suspend fun loadDashboard(): Pair<Int, List<String>> =
        coroutineScope {
            val statsDeferred = async { loadStats() }
            val tasksDeferred = async { loadTodayTasks() }

            Pair(
                statsDeferred.await(),
                tasksDeferred.await()
            )
        }
}
class AsyncPracticeTest {

    private val practice = AsyncPractice()

    @Test
    fun `loadDashboard runs both loads in parallel`() = runTest {
        practice.loadDashboard()

        assertEquals(1000L, currentTime)
    }

    @Test
    fun `sequential loading takes twice as long`() = runTest {
        practice.loadStats()
        practice.loadTodayTasks()

        assertEquals(2000L, currentTime)
    }
}
