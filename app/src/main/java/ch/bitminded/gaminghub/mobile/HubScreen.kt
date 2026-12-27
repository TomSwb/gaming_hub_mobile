package ch.bitminded.gaminghub.mobile

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun HubScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var hasAccess by remember { mutableStateOf(hasFolderAccess(context)) }
    var folderFound by remember {
        mutableStateOf(fileNamesIn(emulationFolder()) != null)
    }
    var refused by remember { mutableStateOf(false) }
    val askAccess = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasAccess = granted
        folderFound = fileNamesIn(emulationFolder()) != null
        refused = !granted
    }
    val openSettings = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        hasAccess = hasFolderAccess(context)
        folderFound = fileNamesIn(emulationFolder()) != null
    }

    if (!hasAccess && refused) {
        MessageScreen(
            message = "Access was refused. In the settings, open Permissions and allow Storage, then come back.",
            button = "Open settings",
            onClick = { openSettings.launch(accessSettingsIntent(context)) },
            modifier = modifier,
        )
    } else if (!hasAccess) {
        MessageScreen(
            message = "Gaming Hub needs access to your files to find your games",
            button = "Allow access",
            onClick = {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    openSettings.launch(accessSettingsIntent(context))
                } else {
                    askAccess.launch(
                        Manifest.permission.READ_EXTERNAL_STORAGE
                    )
                }
            },
            modifier = modifier,
        )
    } else if (!folderFound) {
        MessageScreen(
            message = "No Emulation folder found. Copy it to the phone's internal storage, then try again.",
            button = "Try again",
            onClick = {
                folderFound = fileNamesIn(emulationFolder()) != null
            },
            modifier = modifier,
        )
    } else {
        GameList(
            games = sampleGames(),
            modifier = modifier
        )
    }
}
