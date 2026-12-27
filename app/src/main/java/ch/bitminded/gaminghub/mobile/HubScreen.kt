package ch.bitminded.gaminghub.mobile

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun HubScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var hasAccess by remember { mutableStateOf(hasFolderAccess(context)) }
    var refused by remember { mutableStateOf(false) }
    var result by remember { mutableStateOf<ScanResult?>(null) }
    var scanCount by remember { mutableIntStateOf(0) }
    val askAccess = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasAccess = granted
        refused = !granted
    }
    val openSettings = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        hasAccess = hasFolderAccess(context)
    }

    LaunchedEffect(hasAccess, scanCount) {
        if (hasAccess) {
            result = withContext(Dispatchers.IO) {
                scanGames(emulationFolder())
            }
        }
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
            message = "Gaming Hub needs access to your files to find your games.",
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
    } else {
        ScanScreen(
            result = result,
            onRetry = { scanCount++ },
            modifier = modifier,
        )
    }
}
