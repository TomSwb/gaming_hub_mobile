package ch.bitminded.gaminghub.mobile

fun sampleGames(): List<Game> {
    val platformsByFile = mapOf(
        "Sky Racers (Europe) [SLES-00001].iso" to "PSP",
        "Moon Quest (Europe, Australia) [SCES-00002].iso" to "PS2",
        "Star Garden 2 (Europe) [ABCP01].iso" to "Wii",
        "captain Dot (Europe) [TEST-3].gba" to "GBA",
        "Odd name.iso" to "PS2",
        "Zebra Express (Europe) [TEST-4].nes" to "NES",
        "Paper Lighthouse (USA) [TEST-5].sfc" to "SNES",
        "Turnip Kingdom (Europe) [TEST-6].z64" to "N64",
        "Robot Bakery (Europe) [TEST-7].gba" to "GBA",
        "Frozen Harbour (Japan) [TEST-8].iso" to "GameCube",
        "Pixel Postman (Europe) [TEST-9].gb" to "GB",
        "Cactus Derby (USA) [TEST-10].z64" to "N64",
        "Midnight Ferry (Europe) [TEST-11].iso" to "PSP",
        "Tin Can Knights (Europe) [TEST-12].nes" to "NES",
        "Umbrella Pilots (Europe) [TEST-13].iso" to "GameCube",
        "Velvet Volcano (France) [TEST-14].iso" to "Wii",
        "Giant Teapot (Europe) [TEST-15].sfc" to "SNES",
    )

    return platformsByFile.map { (fileName, platform) ->
            gameFromFileName(fileName).copy(platform = platform)
        }.sortedByTitle()
}
