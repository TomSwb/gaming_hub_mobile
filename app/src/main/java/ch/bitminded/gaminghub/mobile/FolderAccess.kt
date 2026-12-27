package ch.bitminded.gaminghub.mobile

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Environment
import java.io.File
import android.Manifest
import android.content.Intent
import android.net.Uri
import android.provider.Settings

fun hasFolderAccess(context: Context): Boolean {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        return Environment.isExternalStorageManager()
    }
    return context.checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) ==
        PackageManager.PERMISSION_GRANTED
}

fun emulationFolder(): File {
    return File(Environment.getExternalStorageDirectory(), "Emulation")
}

fun fileNamesIn(folder: File): List<String>? {
    return folder.list()?.sorted()
}

fun accessSettingsIntent(context: Context): Intent {
    val address = Uri.parse("package:${context.packageName}")

    return Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, address)
}
