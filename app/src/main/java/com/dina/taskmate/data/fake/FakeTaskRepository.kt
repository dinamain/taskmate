
package com.dina.taskmate.data.fake

import com.dina.taskmate.domain.model.Task
import kotlinx.coroutines.delay

class FakeTaskRepository {

    private val tasks = mutableListOf<Task>()

    suspend fun getTasks(): List<Task> {
        delay(500)
        return tasks.toList()
    }

    suspend fun addTask(task: Task) {
        delay(500)
        tasks.add(task)
    }

    suspend fun deleteTask(id: Long) {
        delay(500)
        tasks.removeAll { task -> task.id == id }
    }
}
