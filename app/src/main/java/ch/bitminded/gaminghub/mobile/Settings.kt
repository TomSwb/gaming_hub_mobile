package ch.bitminded.gaminghub.mobile

import android.content.Context

private const val SETTINGS_FILE = "settings"
private const val VIEW_KEY = "view"

fun saveView(context: Context, view: LibraryView) {
    context.getSharedPreferences(SETTINGS_FILE, Context.MODE_PRIVATE)
        .edit()
        .putString(VIEW_KEY, view.name)
        .apply()
}

fun savedView(context: Context): LibraryView {
    val name = context.getSharedPreferences(SETTINGS_FILE, Context.MODE_PRIVATE)
        .getString(VIEW_KEY, null)

    return LibraryView.entries.find { it.name == name }
        ?: LibraryView.LIST
}
