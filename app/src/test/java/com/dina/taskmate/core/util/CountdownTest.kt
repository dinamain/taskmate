package com.dina.taskmate.core.util

import app.cash.turbine.test
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.currentTime
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CountdownTest {
    @Test
    fun `countdown emits from n down to zero then completes`()=runTest{
        countdown(3).test{
            assertEquals(3, awaitItem())
            assertEquals(2,awaitItem())
            assertEquals(1,awaitItem())
            assertEquals(0, awaitItem())
            awaitComplete()
        }
    }
    @Test
    fun `countdown takes n seconds of virtual time`()=runTest{
            val result=countdown(3).toList()
            assertEquals(listOf(3,2,1,0), result)
            assertEquals(3000L, currentTime)

    }
    @Test
    fun `countdown zero emits zero and completes`() = runTest {
        countdown(0).test {
            assertEquals(0, awaitItem())
            awaitComplete()
        }
    }
}