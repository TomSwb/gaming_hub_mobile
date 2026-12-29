package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun GameRow(
    game: Game,
    selected: Boolean,
    onFocus: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val rowColor = if (selected) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        Color.Transparent
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(rowColor)
            .onFocusChanged {
                if (it.isFocused) {
                    onFocus()
                }
            }
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        GameImage(
            path = game.wide ?: game.cover,
            modifier = Modifier.size(
                width = 96.dp,
                height = 45.dp,
            ),
        )
        Column {
            Text(
                text = game.title
            )
            Text(
                text = game.platform,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Composable
fun GameList(
    games: List<Game>,
    selectedGame: Game?,
    onFocus: (Game) -> Unit,
    onSelect: (Game) -> Unit,
    selectedFocus: FocusRequester,
    modifier: Modifier = Modifier,
) {
    val start = games.indexOf(selectedGame).coerceAtLeast(0)
    val listState = rememberLazyGridState(initialFirstVisibleItemIndex = start)

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 320.dp),
        modifier = modifier,
        state = listState
    ) {
        items(games) { game ->
            GameRow(
                game = game,
                selected = game == selectedGame,
                onFocus = { onFocus(game) },
                onClick = { onSelect(game) },
                modifier = if (game == selectedGame) {
                    Modifier.focusRequester(selectedFocus)
                } else {
                    Modifier
                },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GameRowPreview() {
    val game = gameFromFileName("Sky Racers (Europe) [SLES-00001].iso")
        .copy(platform = "PSP")
    GamingHubMobileTheme {
        GameRow(
            game = game,
            selected = true,
            onFocus = {},
            onClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GameListPreview() {
    GamingHubMobileTheme {
        GameList(
            games = sampleGames(),
            selectedGame = null,
            onFocus = {},
            selectedFocus = remember { FocusRequester() },
            onSelect = {},
        )
    }
}
