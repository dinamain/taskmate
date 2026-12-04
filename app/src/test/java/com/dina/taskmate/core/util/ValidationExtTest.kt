package com.dina.taskmate.core.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidationExtTest {

    @Test
    fun `valid email returns true`() {
        assertTrue("dina@gmail.com".isValidEmail())
    }

    @Test
    fun `valid email with in domain returns true`() {
        assertTrue("dina@gmail.in".isValidEmail())
    }

    @Test
    fun `invalid email without domain extension returns false`() {
        assertFalse("dina@gmail".isValidEmail())
    }

    @Test
    fun `email with fewer than 2 characters after dot returns false`() {
        assertFalse("dina@gmail.c".isValidEmail())
    }

    @Test
    fun `empty email returns false`() {
        assertFalse("".isValidEmail())
    }

    @Test
    fun `email without at symbol returns false`() {
        assertFalse("dinagmail.com".isValidEmail())
    }

    @Test
    fun `email without username returns false`() {
        assertFalse("@gmail.com".isValidEmail())
    }

    @Test
    fun `email without domain returns false`() {
        assertFalse("dina@.com".isValidEmail())
    }

    @Test
    fun `email with leading space returns false`() {
        assertFalse(" dina@gmail.com".isValidEmail())
    }

    @Test
    fun `double dot in domain is accepted (known limitation)`() {
        assertTrue("dina@gmail..com".isValidEmail())
    }
}