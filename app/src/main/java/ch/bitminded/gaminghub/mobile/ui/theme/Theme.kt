package ch.bitminded.gaminghub.mobile.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    background = Ink,
    onBackground = Sky,
    surface = Ink,
    onSurface = Sky,
    onSurfaceVariant = Sky,
    surfaceContainer = Navy,
    primary = Green,
    onPrimary = Ink,
    primaryContainer = Navy,
    onPrimaryContainer = Sky,
    secondaryContainer = Green,
    onSecondaryContainer = Ink,
    outline = Sky,
    outlineVariant = Sky,
    error = Orchid,
)

@Composable
fun GamingHubMobileTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content,
    )
}
