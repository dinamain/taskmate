package com.dina.taskmate.practice

import com.dina.taskmate.domain.model.Category
import com.dina.taskmate.domain.model.Priority
import com.dina.taskmate.domain.model.Task
import org.junit.Test

class ScopePractice {

    @Test
    fun run() {
        val task = Task(
            id = 1L,
            title = "Write README",
            description = null,
            priority = Priority.HIGH,
            category = Category.STUDY,
            dueDate = null,
            isCompleted = false
        )

        // let: object is `it`, returns the lambda result. Good for transforming into something else.
        val upperTitle: String = task.let { it.title.uppercase() }

        // apply: object is `this`, returns the object. Meant for configuring mutable objects; poor fit for an all-val Task.
        val applied: Task = task.apply { println(title) }

        // also: object is `it`, returns the object. Good for side effects (logging) without changing the chain.
        val logged: Task = task.also { println(it) }

        println(upperTitle)
        println(applied == task && logged == task)
    }
}