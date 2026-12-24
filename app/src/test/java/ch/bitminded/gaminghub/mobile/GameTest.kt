package ch.bitminded.gaminghub.mobile

import org.junit.Assert.assertEquals
import org.junit.Test

class GameTest {
    @Test
    fun oddNameIsKeptWhole() {
        val game = gameFromFileName("Odd name.iso")
        assertEquals(Game("Odd name", null, null), game)
    }

    @Test
    fun fullNameSplit() {
        val game = gameFromFileName("Sky Racers (Europe) [SLES-00001].iso")
        assertEquals(Game("Sky Racers", "Europe", "SLES-00001"), game)
    }

    @Test
    fun severalRegionsAreKept() {
        val game = gameFromFileName("Moon Quest (Europe, Australia) [SCES-00002].iso")
        assertEquals(Game("Moon Quest", "Europe, Australia", "SCES-00002"), game)
    }

    @Test
    fun numberInTitleIsKept() {
        val game = gameFromFileName("Star Garden 2 (Europe) [ABCP01].iso")
        assertEquals(Game("Star Garden 2", "Europe", "ABCP01"), game)
    }

    @Test
    fun nameWithoutRegionIsKeptWhole() {
        val game = gameFromFileName("No region [TEST-1].iso")
        assertEquals(Game("No region [TEST-1]", null, null), game)
    }
}


