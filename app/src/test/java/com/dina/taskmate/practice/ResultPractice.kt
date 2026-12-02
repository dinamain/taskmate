package com.dina.taskmate.practice

import org.junit.Test

sealed interface Result {
    data class Success(val data: String) : Result
    data class Error(val message: String) : Result
    data object Loading : Result
    data object Empty : Result
}

fun render(result: Result): String = when (result) {
    is Result.Success -> "Success: ${result.data}"
    is Result.Error -> "Error: ${result.message}"
    Result.Loading -> "Loading..."
    Result.Empty -> "Nothing to show"
}

class ResultPractice {

    @Test
    fun run() {
        val results = listOf(
            Result.Success("5 tasks loaded"),
            Result.Error("No internet"),
            Result.Loading,
            Result.Empty
        )
        results.forEach { println(render(it)) }
        println(Result.Loading)
    }
}