package ch.bitminded.gaminghub.mobile

data class LaunchLine(
    val component: String,
    val action: String?,
    val data: String?,
    val extras: Map<String, String>,
)

fun launchLineFromText(text: String): LaunchLine? {
    val words = text.split(' ').filter { it.isNotEmpty() }
    var component: String? = null
    var action: String? = null
    var data: String? = null
    val extras = mutableMapOf<String, String>()
    var i = 0

    while (i < words.size) {
        when (words[i]) {
            "-n" -> component = words.getOrNull(i + 1) ?: return null
            "-a" -> action = words.getOrNull(i + 1) ?: return null
            "-d" -> data = words.getOrNull(i + 1) ?: return null
            "--es" -> {
                val name = words.getOrNull(i + 1) ?: return null
                val value = words.getOrNull(i + 2) ?: return null
                extras[name] = value
            }
            else -> return null
        }
        i += if (words[i] == "--es") {
            3
        } else {
            2
        }
    }

    if (component == null) {
        return null
    }
    return LaunchLine(component, action, data, extras)
}

private fun fillIn(text: String, values: Map<String, String>): String {
    var result = text

    for ((placeholder, value) in values) {
        result = result.replace(placeholder, value)
    }
    return result
}

fun fillLaunchLine(line: LaunchLine, values: Map<String, String>): LaunchLine {
    return line.copy(
        data = line.data?.let { fillIn(it, values) },
        extras = line.extras.mapValues { fillIn(it.value, values) },
    )
}
