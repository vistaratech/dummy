package com.example.companion2

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DummyPeersTest {
    @Test
    fun beaconRoundTripAndSelfFilter() {
        val encoded = DummyPeers.encodeBeacon(
            DummyPeers.Beacon(
                id = "peer-b",
                name = "Workshop",
                voice = "Charon",
                port = 47803,
                seesPerson = true,
                busy = false
            )
        )
        val parsed = DummyPeers.parseBeacon(encoded, selfId = "peer-a")
        assertEquals("peer-b", parsed?.id)
        assertEquals("Workshop", parsed?.name)
        assertEquals("Charon", parsed?.voice)
        assertEquals(47803, parsed?.port)
        assertTrue(parsed?.seesPerson == true)
        assertFalse(parsed?.busy == true)

        // Ignore own beacons and malformed payloads
        assertNull(DummyPeers.parseBeacon(encoded, selfId = "peer-b"))
        assertNull(DummyPeers.parseBeacon("{not json", selfId = "peer-a"))
        assertNull(DummyPeers.parseBeacon("""{"id":"x","port":0}""", selfId = "peer-a"))
    }

    @Test
    fun audioFollowsUserBetweenDummies() {
        // Standing in front of this Dummy: play both its own lines and the peer's lines
        assertTrue(DummyPeers.shouldPlayLocally(localSees = true, peerSees = false, isLocalLine = true))
        assertTrue(DummyPeers.shouldPlayLocally(localSees = true, peerSees = false, isLocalLine = false))

        // Walked over to the other Dummy: stay quiet here so the other Dummy plays both
        assertFalse(DummyPeers.shouldPlayLocally(localSees = false, peerSees = true, isLocalLine = true))
        assertFalse(DummyPeers.shouldPlayLocally(localSees = false, peerSees = true, isLocalLine = false))

        // Nobody visible at either Dummy: each plays only its own lines
        assertTrue(DummyPeers.shouldPlayLocally(localSees = false, peerSees = false, isLocalLine = true))
        assertFalse(DummyPeers.shouldPlayLocally(localSees = false, peerSees = false, isLocalLine = false))
    }

    @Test
    fun labelsDuplicateNames() {
        val peers = listOf(
            DummyPeers.Peer("1", "Dummy", "Puck", "192.168.1.42", 47803, seesPerson = false, busy = false, lastSeen = 1L),
            DummyPeers.Peer("2", "Dummy", "Charon", "192.168.1.87", 47803, seesPerson = true, busy = false, lastSeen = 1L),
            DummyPeers.Peer("3", "Workshop", "Kore", "192.168.1.99", 47803, seesPerson = false, busy = false, lastSeen = 1L)
        )
        val labels = DummyPeers.displayNames(peers, selfName = "Dummy")
        assertEquals("Dummy (Puck, .42)", labels["1"])
        assertEquals("Dummy (Charon, .87)", labels["2"])
        assertEquals("Workshop", labels["3"])
    }
}
