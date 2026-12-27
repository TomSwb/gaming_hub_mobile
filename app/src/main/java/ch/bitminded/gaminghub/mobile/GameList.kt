package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun GameRow(game: Game, selected: Boolean, onClick: () -> Unit) {
    val rowColor = if (selected) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        Color.Transparent
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(rowColor)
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
                text = game.platform
            )
        }
    }
}

@Composable
fun GameList(
    games: List<Game>,
    selectedGame: Game?,
    onSelect: (Game) -> Unit,
    modifier: Modifier = Modifier,
) {
    val start = games.indexOf(selectedGame).coerceAtLeast(0)
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = start)

    LazyColumn(
        modifier = modifier,
        state = listState
    ) {
        items(games) { game ->
            GameRow(game = game, selected = game == selectedGame, onClick = { onSelect(game) })
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GameRowPreview() {
    val game = gameFromFileName("Sky Racers (Europe) [SLES-00001].iso")
        .copy(platform = "PSP")
    GamingHubMobileTheme { GameRow(game = game, selected = true, onClick = {}) }
}

@Preview(showBackground = true)
@Composable
private fun GameListPreview() {
    GamingHubMobileTheme {
        GameList(
            games = sampleGames(),
            selectedGame = null,
            onSelect = {},
        )
    }
}
