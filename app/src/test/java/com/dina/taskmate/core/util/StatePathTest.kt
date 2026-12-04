package com.dina.taskmate.core.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class StatePathTest {

    @Test
    fun `get returns value three levels deep`() {
        val data = mapOf(
            "a" to mapOf(
                "b" to mapOf(
                    "c" to "x"
                )
            )
        )

        val result = StatePath.get(data, "a.b.c")

        assertEquals("x", result)
    }

    @Test
    fun `get returns null when middle key is missing`() {
        val data = mapOf(
            "a" to mapOf(
                "b" to mapOf(
                    "c" to "x"
                )
            )
        )

        val result = StatePath.get(data, "a.z.c")

        assertNull(result)
    }

    @Test
    fun `get returns null when path goes through non-map value`() {
        val data = mapOf(
            "a" to mapOf(
                "b" to 5
            )
        )

        val result = StatePath.get(data, "a.b.c")

        assertNull(result)
    }

    @Test
    fun `get returns top level value`() {
        val data = mapOf(
            "name" to "Dina"
        )

        val result = StatePath.get(data, "name")

        assertEquals("Dina", result)
    }
}