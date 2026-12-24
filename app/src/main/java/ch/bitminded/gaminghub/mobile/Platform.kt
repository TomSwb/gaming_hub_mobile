package ch.bitminded.gaminghub.mobile

data class Platform(
    val name: String,
    val folder: String,
    val extensions: List<String>,
    val cover: String?,
    val wide: String?,
    val launch: String?,
)

data class PlatformsResult(
    val platforms: List<Platform>,
    val errors: List<String>,
)

private fun sectionsFromText(text: String): Map<String, Map<String, String>> {
    val sections = mutableMapOf<String, MutableMap<String, String>>()
    var section = mutableMapOf<String, String>()

    for (rawLine in text.lines()) {
        val line = rawLine.trim()
        if (line.startsWith("[") && line.endsWith("]")) {
            section = mutableMapOf()
            sections[line.removeSurrounding("[", "]")] = section
        } else if (!line.startsWith("#") && '=' in line) {
            val key = line.substringBefore('=').trim()
            val value = line.substringAfter('=').trim()
            section[key] = value
        }
    }
    return sections
}

private fun platformFromSection(name: String, values: Map<String, String>): Platform? {
    val folder = values["folder"] ?: return null
    val extensions = values["extensions"] ?: return null

    return Platform(
        name = name,
        folder = folder,
        extensions = extensions.split(';')
            .map { it.trim().lowercase() }
            .filter { it.isNotEmpty() },
        cover = values["cover"],
        wide = values["wide"],
        launch = values["launch"],
    )
}

fun platformsFromText(text: String): PlatformsResult {
    val platforms = mutableListOf<Platform>()
    val errors = mutableListOf<String>()

    for ((name, values) in sectionsFromText(text)) {
        val platform = platformFromSection(name, values)
        if (platform != null) {
            platforms.add(platform)
        } else {
            errors.add("[$name] skipped: folder or extensions missing")
        }
    }
    return PlatformsResult(platforms, errors)
}
