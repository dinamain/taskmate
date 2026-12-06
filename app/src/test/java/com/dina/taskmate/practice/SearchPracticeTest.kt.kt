
package com.dina.taskmate.practice

import app.cash.turbine.test
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class SearchPracticeTest {

    @Test
    fun `debounce ignores rapid queries and searches only latest query`() = runTest {
        val practice = SearchPractice()

        practice.searchResults.test {

            // User types quickly
            practice.queryFlow.value = "k"
            delay(100)

            practice.queryFlow.value = "ko"
            delay(100)

            practice.queryFlow.value = "kot"

            // Wait for search result
            assertEquals(
                listOf("Kotlin"),
                awaitItem()
            )

            // Only one API search should happen
            assertEquals(1, practice.searchCalls)

            cancelAndIgnoreRemainingEvents()
        }
    }
}
