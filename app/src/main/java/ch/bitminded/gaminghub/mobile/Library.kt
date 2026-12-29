package ch.bitminded.gaminghub.mobile

fun List<Game>.searchTitle(query: String): List<Game> {
    val text = query.trim()

    return filter { it.title.contains(text, ignoreCase = true) }
}

fun List<Game>.filterPlatform(platform: String?): List<Game> {
    if (platform == null) {
        return this
    }
    return filter { it.platform == platform }
}

fun List<Game>.sortedByTitle(): List<Game> {
    return sortedBy { it.title.lowercase() }
}

fun List<Game>.platformNames(): List<String> {
    return map { it.platform }
        .distinct()
        .sortedBy { it.lowercase() }
}

fun nextPlatform(platforms: List<String>, selected: String?, step: Int): String? {
    val choices = listOf(null) + platforms
    val index = (choices.indexOf(selected) + step).mod(choices.size)

    return choices[index]
}
