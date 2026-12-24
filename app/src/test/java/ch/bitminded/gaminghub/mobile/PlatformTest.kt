package ch.bitminded.gaminghub.mobile

import org.junit.Assert.assertEquals
import org.junit.Test

class PlatformTest {

    @Test
    fun oneSectionIsRead() {
        val text = """
            [PSP]
            folder=roms/psp
            extensions=iso;cso
        """.trimIndent()
        val platforms = platformsFromText(text).platforms

        val expected = Platform("PSP", "roms/psp", listOf("iso", "cso"), null, null, null)
        assertEquals(listOf(expected), platforms)
    }

    @Test
    fun fullFileIsRead() {
        val text = """
            # My platforms
            [GBA]
            folder = roms/gba
            extensions=gba
            cover=covers/gba/%i.png
            wide=covers/wide/%i.jpg

            [PSP]
            folder=roms/psp
            extensions=iso; CSO;
            launch=open file=%f
        """.trimIndent()
        val platforms = platformsFromText(text).platforms

        val gba = Platform("GBA", "roms/gba", listOf("gba"), "covers/gba/%i.png", "covers/wide/%i.jpg", null)
        val psp = Platform("PSP", "roms/psp", listOf("iso", "cso"), null, null, "open file=%f")
        assertEquals(listOf(gba, psp), platforms)
    }

    @Test
    fun brokenSectionIsSkipped() {
        val text = """
            [GBA]
            folder=roms/gba
            extensions=gba
            [NES]
            folder=roms/nes
            [PSP]
            folder=roms/psp
            extensions=iso
        """.trimIndent()
        val result = platformsFromText(text)
        val names = result.platforms.map { it.name }

        assertEquals(listOf("GBA", "PSP"), names)
        assertEquals(listOf("[NES] skipped: folder or extensions missing"), result.errors)
    }
}
