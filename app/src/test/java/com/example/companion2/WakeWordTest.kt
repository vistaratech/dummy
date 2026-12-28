package com.example.companion2

import org.junit.Assert.assertEquals
import org.junit.Test

class WakeWordTest {
    @Test
    fun listensForItsName() {
        assertEquals(listOf("dummy"), wakePhrases("Dummy"))
    }

    @Test
    fun takesSeveralWakeWordsAndTidiesThem() {
        assertEquals(listOf("dummy", "hey robot"), wakePhrases(" Dummy, Hey Robot ,, dummy"))
        assertEquals(emptyList<String>(), wakePhrases(" , "))
    }
}
