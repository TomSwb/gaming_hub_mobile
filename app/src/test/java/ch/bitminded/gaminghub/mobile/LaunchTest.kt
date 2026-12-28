package ch.bitminded.gaminghub.mobile

import org.junit.Assert.assertEquals
import org.junit.Test

class LaunchTest {

    @Test
    fun extrasAreRead() {
        val line = launchLineFromText("-n  org.example.disc/.GameActivity --es file %f --es core nes.so")
        val expected = LaunchLine("org.example.disc/.GameActivity", null, null, mapOf("file" to "%f", "core" to "nes.so"))

        assertEquals(expected, line)
    }

    @Test
    fun actionAndDataAreRead() {
        val line = launchLineFromText("-n org.example.card/.MainActivity -a android.intent.action.VIEW -d %u")
        val expected = LaunchLine("org.example.card/.MainActivity", "android.intent.action.VIEW", "%u", emptyMap())

        assertEquals(expected, line)
    }

    @Test
    fun brokenLinesGiveNull() {

        assertEquals(null, launchLineFromText(""))
        assertEquals(null, launchLineFromText("-a android.intent.action.VIEW"))
        assertEquals(null, launchLineFromText("-n"))
        assertEquals(null, launchLineFromText("-n org.example.disc/.GameActivity --es file"))
        assertEquals(null, launchLineFromText("-n org.example.disc/.GameActivity --ei file 3"))
    }

    @Test
    fun placeholdersAreFilledIn() {
        val path = "/sdcard/roms/nes/Zebra Express (Europe) [TEST-4].nes"
        val line = LaunchLine(
            "org.example.disc/.GameActivity",
            null,
            "%u",
            mapOf("file" to "%f", "core" to "nes.so"),
        )
        val filled = fillLaunchLine(line, mapOf("%f" to path, "%u" to "content://test"))
        val expected = LaunchLine(
            "org.example.disc/.GameActivity",
            null,
            "content://test",
            mapOf("file" to path, "core" to "nes.so"),
        )

        assertEquals(expected, filled)
    }
}
