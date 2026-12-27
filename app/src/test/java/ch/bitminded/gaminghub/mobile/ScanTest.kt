package ch.bitminded.gaminghub.mobile

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.Rule
import org.junit.rules.TemporaryFolder
import java.io.File

class ScanTest {
    @get:Rule
    val folder = TemporaryFolder()

    @Test
    fun onlyRightExtensionsBecomeGames() {
        val platform = Platform("PSP", "roms/psp", listOf("iso", "cso"), null, null, null)
        val fileNames = listOf(
            "Sky Racers (Europe) [SLES-00001].ISO",
            "notes.txt",
            "iso",
            "Odd name.cso",
        )
        val expected = listOf(
            Game("Sky Racers", "Europe", "SLES-00001", "PSP"),
            Game("Odd name", null, null, "PSP")
        )

        assertEquals(expected, gamesFromFileNames(platform, fileNames))
    }

    @Test
    fun scanFindsTheGames() {
        val text = """
            [PSP]
            folder=roms/psp
            extensions=iso
            [NES]
            folder=roms/nes
            extensions=nes
            [GBA]
            folder=roms/gba
        """.trimIndent()

        folder.newFile("platforms.ini").writeText(text)
        folder.newFolder("roms", "psp", "Backup.iso")
        folder.newFile("roms/psp/Sky Racers (Europe) [SLES-00001].iso")
        folder.newFile("roms/psp/captain Dot (Europe) [TEST-3].iso")

        val expected = ScanResult.Found(
            listOf(
                Game("captain Dot", "Europe", "TEST-3", "PSP"),
                Game("Sky Racers", "Europe", "SLES-00001", "PSP"),
            ),
            listOf("[GBA] skipped: folder or extensions missing"),
        )
        assertEquals(expected, scanGames(folder.root))
    }

    @Test
    fun missingFolderIsReported() {
        assertEquals(ScanResult.NoFolder, scanGames(File(folder.root, "missing")))
    }

    @Test
    fun missingPlatformsFileIsReported() {
        assertEquals(ScanResult.NoPlatformsFile, scanGames(folder.root))
    }

    @Test
    fun gameGetTheirCover() {
        val platform = Platform(
            "NES", "roms/nes",
            listOf("nes"), "covers/nes/%i.png",
            null, null
        )
        val fileNames = listOf(
            "Zebra Express (Europe) [TEST-4].nes",
            "Odd name.nes",
        )
        val covers = gamesFromFileNames(platform, fileNames).map{ it.cover }

        assertEquals(listOf("covers/nes/TEST-4.png", null), covers)
        assertEquals(null, coverPath(platform.copy(cover = null), "TEST-4"))
    }
}
