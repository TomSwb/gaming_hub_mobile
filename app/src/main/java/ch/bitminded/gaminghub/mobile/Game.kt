package ch.bitminded.gaminghub.mobile

import java.io.Serializable

data class Game(
    val title: String,
    val region: String?,
    val id: String?,
    val platform: String = "",
    val cover: String? = null,
    val wide: String? = null,
    val file: String = "",
) : Serializable

private val NAME_PATTERN = Regex(
    """(.+) \(([^()]+)\) \[([^\[\]]+)]"""
)

fun gameFromFileName(fileName: String): Game {
    val name = fileName.substringBeforeLast('.')
    val match = NAME_PATTERN.matchEntire(name)

    if (match == null) {
        return Game(
            title = name,
            region = null,
            id = null,
        )
    }
    return Game(
        title = match.groupValues[1],
        region = match.groupValues[2],
        id = match.groupValues[3],
    )
}

