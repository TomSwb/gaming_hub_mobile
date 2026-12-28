package ch.bitminded.gaminghub.mobile

import java.io.File

sealed interface ScanResult {
    data object NoFolder : ScanResult
    data object NoPlatformsFile : ScanResult
    data class Found(
        val games: List<Game>,
        val errors: List<String>,
        val platforms: List<Platform> = emptyList(),
    ) : ScanResult
}

fun imagePath(pattern: String?, id: String?): String? {
    if (id == null) {
        return null
    }
    return pattern?.replace("%i", id)
}

fun existingImage(folder: File, path: String?): String? {
    if (path == null || !File(folder, path).isFile) {
        return null
    }
    return path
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
            cover = imagePath(platform.cover, game.id),
            wide = imagePath(platform.wide, game.id),
            file = "${platform.folder}/$it"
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

    val checked = games.map {
        it.copy(
            cover = existingImage(folder, it.cover),
            wide = existingImage(folder, it.wide),
        )
    }

    return ScanResult.Found(checked.sortedByTitle(), result.errors, result.platforms)
}

