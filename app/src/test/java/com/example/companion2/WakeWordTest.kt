package com.example.companion2

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WakeWordTest {
    @Test
    fun itsTrainedNamesUseTheFastEar() {
        assertTrue(onlyFastNames("orbit, orby"))
        assertTrue(onlyFastNames(" Orbit "))
        assertTrue(onlyFastNames("orbit,or-bee,orbie"))
    }

    @Test
    fun otherWakeWordsUseTheSpeechRecognizer() {
        assertFalse(onlyFastNames("hey computer"))
        assertFalse(onlyFastNames("orbit, buddy"))  // one unknown word: the fast ear can't hear it
        assertFalse(onlyFastNames(""))
        assertFalse(onlyFastNames(" , "))
    }

    @Test
    fun dummyUsesTheSpeechRecognizer() {
        assertFalse(onlyFastNames("dummy"))
        assertEquals(listOf("dummy"), wakePhrases("Dummy"))
    }

    @Test
    fun theSpeechRecognizerListensForSoundAlikes() {
        val phrases = wakePhrases("Orbit, orby")
        assertTrue("orbit" in phrases)
        assertTrue("or bit" in phrases)
        assertTrue("or bee" in phrases)
        assertEquals(phrases.size, phrases.distinct().size)
        assertEquals(listOf("hey computer"), wakePhrases("Hey Computer"))
    }
}
