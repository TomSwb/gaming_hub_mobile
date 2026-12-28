package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun ScanScreen(result: ScanResult?, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    when (result) {
        null -> {}
        ScanResult.NoFolder -> MessageScreen(
            message = "No Emulation folder found. Copy it to the phone's internal storage, then try again.",
            button = "Try again",
            onClick = onRetry,
            modifier = modifier,
        )

        ScanResult.NoPlatformsFile -> MessageScreen(
            message = "platforms.ini is missing from the Emulation folder, or can't be read. Copy it there, then try again.",
            button = "Try again",
            onClick = onRetry,
            modifier = modifier,
        )

        is ScanResult.Found -> FoundScreen(
            found = result,
            onRetry = onRetry,
            modifier = modifier
        )
    }
}

@Composable
fun FoundScreen(found: ScanResult.Found, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var selectedGame by rememberSaveable { mutableStateOf<Game?>(null) }
    var view by rememberSaveable { mutableStateOf(savedView(context)) }
    var message by remember { mutableStateOf<String?>(null) }
    val searchState = rememberTextFieldState()
    var selectedPlatform by rememberSaveable { mutableStateOf<String?>(null) }
    val isWide = LocalWindowInfo.current.containerDpSize.width >= 600.dp

    val onTap: (Game) -> Unit = { game ->
        if (game == selectedGame) {
            val platform = found.platforms.find {
                it.name == game.platform
            }
            message = startGame(context, game, platform)
        } else {
            selectedGame = game
            message = null
        }
    }

    val shownGames = found.games
        .filterPlatform(selectedPlatform)
        .searchTitle(searchState.text.toString())

    Column(modifier = modifier) {
        for (error in found.errors) {
            ErrorLine("platforms.ini: $error")
        }
        message?.let { ErrorLine(it) }

        if (found.games.isEmpty()) {
            MessageScreen(
                message = "No game found. Copy your games into the folders named in platforms.ini, then try again.",
                button = "Try again",
                onClick = onRetry,
            )
        } else {
            if (!isWide) {
                SearchBox(
                    state = searchState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (isWide) {
                    SearchBox(
                        state = searchState,
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 4.dp)
                    )
                }
                ViewToggle(
                    view = view,
                    onChange = {
                        view = it
                        saveView(context, it)
                    },
                )
                PlatformFilter(
                    platforms = found.games.platformNames(),
                    selected = selectedPlatform,
                    onChange = { selectedPlatform = it }
                )
            }
            if (shownGames.isEmpty() && selectedPlatform != null) {
                Text(
                    text = "No game matches \"${searchState.text}\" on $selectedPlatform.",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            when (view) {
                LibraryView.LIST ->
                    GameList(
                        games = shownGames,
                        selectedGame = selectedGame,
                        onSelect = onTap,
                    )

                LibraryView.GRID ->
                    GameGrid(
                        games = shownGames,
                        selectedGame = selectedGame,
                        onSelect = onTap,
                    )
            }
        }
    }
}

@Composable
private fun ErrorLine(text: String) {
    Text(
        text = text,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        color = MaterialTheme.colorScheme.error,
    )
}

@Preview(showBackground = true)
@Composable
private fun FoundScreenPreview() {
    val found = ScanResult.Found(
        games = sampleGames(),
        errors = listOf("[GBA] skipped: folder or extensions missing.")
    )
    GamingHubMobileTheme { FoundScreen(found = found, onRetry = {}) }
}

