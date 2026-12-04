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
        val data = mapOf("name" to "Dina")

        val result = StatePath.get(data, "name")

        assertEquals("Dina", result)
    }

    @Test
    fun `set updates an existing path`() {
        val data = mapOf(
            "user" to mapOf(
                "name" to "Dina"
            )
        )

        val result = StatePath.set(data, "user.name", "Alex")

        assertEquals("Alex", StatePath.get(result, "user.name"))
    }

    @Test
    fun `set creates missing nested levels`() {
        val data = emptyMap<String, Any?>()

        val result = StatePath.set(
            data,
            "payload.address.pin",
            673001
        )

        assertEquals(673001, StatePath.get(result, "payload.address.pin"))
    }

    @Test
    fun `set does not modify the original map`() {
        val original = mapOf(
            "user" to mapOf(
                "name" to "Dina"
            )
        )

        val result = StatePath.set(original, "user.name", "Alex")

        assertEquals("Dina", StatePath.get(original, "user.name"))
        assertEquals("Alex", StatePath.get(result, "user.name"))
    }

    @Test
    fun `set preserves sibling keys`() {
        val original = mapOf(
            "payload" to mapOf(
                "leadStatus" to "ACTIVE"
            )
        )

        val result = StatePath.set(
            original,
            "payload.address.pin",
            673001
        )

        assertEquals(
            "ACTIVE",
            StatePath.get(result, "payload.leadStatus")
        )

        assertEquals(
            673001,
            StatePath.get(result, "payload.address.pin")
        )
    }
}