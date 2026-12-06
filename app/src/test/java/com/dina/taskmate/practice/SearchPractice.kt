
package com.dina.taskmate.practice

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class SearchPractice {

    var searchCalls = 0

    private val items = listOf(
        "Kotlin",
        "Compose",
        "Coroutines",
        "Koin"
    )

    // Holds the latest search query
    val queryFlow = MutableStateFlow("")

    // Simulates an API search
    fun fakeSearch(query: String): Flow<List<String>> {
        searchCalls++

        return flow {
            delay(500)

            val results = items.filter { item ->
                item.contains(query, ignoreCase = true)
            }

            emit(results)
        }
    }

    // Debounces queries and searches only for the latest query
    val searchResults: Flow<List<String>> = queryFlow
        .debounce(300)
        .flatMapLatest { query ->
            fakeSearch(query)
        }
}
