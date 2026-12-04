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
}