package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun GameTile(
    game: Game,
    selected: Boolean,
    onFocus: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tileColor = if (selected) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        Color.Transparent
    }

    Column(
        modifier = modifier
            .background(tileColor)
            .onFocusChanged {
                if (it.isFocused) {
                    onFocus()
                }
            }
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        GameImage(
            path = game.cover,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f / 3f),
        )
        Text(
            text = game.title,
            minLines = 1,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = game.platform,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
fun GameGrid(
    games: List<Game>,
    selectedGame: Game?,
    onFocus: (Game) -> Unit,
    onSelect: (Game) -> Unit,
    selectedFocus: FocusRequester,
    modifier: Modifier = Modifier,
) {
    val start = games.indexOf(selectedGame).coerceAtLeast(0)
    val gridState = rememberLazyGridState(initialFirstVisibleItemIndex = start)

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 110.dp),
        modifier = modifier,
        state = gridState,
    ) {
        items(games) { game ->
            GameTile(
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
private fun GameGridPreview() {
    val games = sampleGames()

    GamingHubMobileTheme {
        GameGrid(
            games = games,
            selectedGame = games.first(),
            onFocus = {},
            selectedFocus = remember { FocusRequester() },
            onSelect = {},
        )
    }
}
