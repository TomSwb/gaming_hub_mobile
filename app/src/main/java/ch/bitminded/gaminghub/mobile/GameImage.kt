package ch.bitminded.gaminghub.mobile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import java.io.File

@Composable
fun GameImage(path: String?, modifier: Modifier = Modifier) {
    val file = path?.let { File(emulationFolder(), it) }

    AsyncImage(
        model = file,
        contentDescription = null,
        modifier = modifier,
        error = painterResource(R.drawable.remote_icon),
        contentScale = ContentScale.Fit,
    )
}
