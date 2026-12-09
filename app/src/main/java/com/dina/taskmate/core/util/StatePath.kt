package com.dina.taskmate.core.util

object StatePath {

    fun get(map: Map<String, Any?>, path: String): Any? {
        val keys = path.split(".")
        var current: Any? = map

        for (key in keys) {
            val currentMap = current as? Map<*, *> ?: return null
            current = currentMap[key]
        }

        return current
    }

    @Suppress("UNCHECKED_CAST")
    fun set(
        map: Map<String, Any?>,
        path: String,
        value: Any?
    ): Map<String, Any?> {
        val parts = path.split(".")
        val head = parts.first()
        val rest = parts.drop(1).joinToString(".")

        if (rest.isEmpty()) {
            return map + (head to value)
        }

        val child = map[head] as? Map<String, Any?> ?: emptyMap()
        val newChild = set(child, rest, value)

        return map + (head to newChild)
    }
}