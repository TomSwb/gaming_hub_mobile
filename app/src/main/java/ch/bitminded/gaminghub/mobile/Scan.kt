package ch.bitminded.gaminghub.mobile

import java.io.File

sealed interface ScanResult {
    data object NoFolder : ScanResult
    data object NoPlatformsFile : ScanResult
    data class Found(
        val games: List<Game>,
        val errors: List<String>,
    ) : ScanResult
}

fun coverPath(platform: Platform, id: String?): String? {
    if (id == null) {
        return null
    }
    return platform.cover?.replace("%i", id)
}

fun gamesFromFileNames(platform: Platform, fileNames: List<String>): List<Game> {
    val matching = fileNames.filter {
        it.substringAfterLast('.', "")
            .lowercase() in platform.extensions
    }

    return matching.map {
        val game = gameFromFileName(it)
        game.copy(
            platform = platform.name,
            cover = coverPath(platform, game.id),
        )
    }
}

fun scanGames(folder: File): ScanResult {
    if (fileNamesIn(folder) == null) {
        return ScanResult.NoFolder
    }
    val text = textIn(File(folder, "platforms.ini"))
        ?: return ScanResult.NoPlatformsFile
    val result = platformsFromText(text)
    val games = mutableListOf<Game>()

    for (platform in result.platforms) {
        val fileNames = fileNamesIn(File(folder, platform.folder))
            ?: emptyList()
        games.addAll(gamesFromFileNames(platform, fileNames))
    }
    return ScanResult.Found(games.sortedByTitle(), result.errors)
}
