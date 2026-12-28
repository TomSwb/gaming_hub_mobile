package ch.bitminded.gaminghub.mobile

import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.DocumentsContract
import org.w3c.dom.Document
import java.io.File

fun intentFromLine(line: LaunchLine): Intent? {
    val component = ComponentName.unflattenFromString(line.component) ?: return null
    val intent = Intent(line.action)

    intent.component = component
    intent.data = line.data?.let { Uri.parse(it) }
    for ((name, value) in line.extras) {
        intent.putExtra(name, value)
    }
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return intent
}

fun documentAddress(folder: String, file: String): String {
    val authority = "com.android.externalstorage.documents"
    val base = "primary:${emulationFolder().name}"
    val tree = DocumentsContract.buildTreeDocumentUri(authority, "$base/$folder")
    val address = DocumentsContract.buildDocumentUriUsingTree(tree, "$base/$file")

    return address.toString()
}

fun startGame(context: Context, game: Game, platform: Platform?): String? {
    val text = platform?.launch ?: return "${game.platform} has no launch line in platforms.ini."
    val unreadable = "The launch line of ${game.platform} can't be read. Check it in platforms.ini."
    val line = launchLineFromText(text) ?: return unreadable
    val path = File(emulationFolder(), game.file).path
    val filled = fillLaunchLine(line, mapOf("%f" to path, "%u" to documentAddress(platform.folder, game.file)))
    val intent = intentFromLine(filled) ?: return unreadable

    try {
        context.startActivity(intent)
    } catch (error: ActivityNotFoundException) {
        return "The emulator for ${game.platform} isn't installed, or its name in platforms.ini is wrong."
    } catch (error: SecurityException) {
        return "The emulator for ${game.platform} doesn't let other apps open it this way."
    }
    return null
}
