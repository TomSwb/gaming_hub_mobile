package ch.bitminded.gaminghub.mobile

import org.junit.Assert.assertEquals
import org.junit.Test

class LibraryTest {
    private val games = listOf(
        Game("Star Garden 2", "Europe", "ABCP01", "Wii"),
        Game("Moon Quest", "Europe", "TEST-2", "PSP"),
        Game("captain Dot", "Europe", "TEST-3", "GBA"),
        Game("Sky Racers", "Europe", "TEST-4", "PSP"),
    )

    @Test
    fun searchLooksInTitles() {
        val titles = games.searchTitle(" DOT ").map { it.title }

        assertEquals(listOf("captain Dot"), titles)
        assertEquals(games, games.searchTitle(""))
        assertEquals(emptyList<Game>(), games.searchTitle("zzz"))
    }

    @Test
    fun filterKeepsOnePlatform() {
        val titles = games.filterPlatform("PSP").map { it.title }

        assertEquals(listOf("Moon Quest", "Sky Racers"), titles)
        assertEquals(games, games.filterPlatform(null))
    }

    @Test
    fun gamesAreSortedByTitle() {
        val titles = games.sortedByTitle().map { it.title }
        val pspTitles = games.filterPlatform("PSP")
            .searchTitle("r")
            .sortedByTitle()
            .map { it.title }

        assertEquals(listOf("captain Dot", "Moon Quest", "Sky Racers", "Star Garden 2"), titles)
        assertEquals(listOf("Sky Racers"), pspTitles)
    }

    @Test
    fun platformNamesAreSortedOnce() {
        val mixed = listOf("NES", "GB", "GameCube")
            .map { Game("Odd name", null, null, it)}

        assertEquals(listOf("GBA", "PSP", "Wii"), games.platformNames())
        assertEquals(listOf("GameCube", "GB", "NES"), mixed.platformNames())
    }

    @Test
    fun platformsGoRound() {
        val platforms = listOf("GBA", "PSP", "Wii")

        assertEquals("GBA", nextPlatform(platforms, null, 1))
        assertEquals("PSP", nextPlatform(platforms, "GBA", 1))
        assertEquals(null, nextPlatform(platforms, "Wii", 1))
        assertEquals("Wii", nextPlatform(platforms, null, -1))
        assertEquals(null, nextPlatform(platforms, "GBA", -1))
    }
}
