package com.dina.taskmate.practice

import org.junit.Test
import org.junit.Assert.assertEquals

fun calculate(a: Int, b: Int, op: (Int, Int) -> Int): Int = op(a, b)

class LambdaPractice {

    @Test
    fun run() {

        val addition: (Int, Int) -> Int = { x, y -> x + y }
        val multiply: (Int, Int) -> Int = { x, y -> x * y }
        val subtract: (Int, Int) -> Int = { x, y -> x - y }

        val divide: (Int, Int) -> Int = { x, y ->
            if (y != 0) {
                x / y
            } else {
                throw ArithmeticException("Cannot divide by zero")
            }
        }

        val sum = calculate(6, 3, addition)
        val product = calculate(6, 3, multiply)
        val difference = calculate(6, 3, subtract)
        val quotient = calculate(6, 3, divide)

        val trailingResult = calculate(10, 5) { a, b -> a + b }

        val referenceResult = calculate(6, 3, Int::plus)

        val result = runCatching {
            calculate(10, 0, divide)
        }.getOrNull()

        assertEquals(9, sum)
        assertEquals(18, product)
        assertEquals(3, difference)
        assertEquals(2, quotient)
        assertEquals(15, trailingResult)
        assertEquals(9, referenceResult)
        assertEquals(null, result)
    }
}