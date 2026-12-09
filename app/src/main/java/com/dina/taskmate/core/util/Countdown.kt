
package com.dina.taskmate.core.util

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

fun countdown(seconds: Int): Flow<Int> = flow {
    require(seconds>=0){"seconds must be non-negative"}
    for (number in seconds downTo 0) {
        emit(number)

        if (number > 0) {
            delay(1000)
        }
    }
}
