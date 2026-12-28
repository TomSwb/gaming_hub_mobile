package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

private const val ALL_PLATFORMS = "All platforms"

@Composable
fun PlatformFilter(
    platforms: List<String>,
    selected: String?,
    onChange: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        OutlinedButton(onClick = { expanded = true }) {
            Text(
                text = selected ?: ALL_PLATFORMS,
            )
            Icon(
                painter = painterResource(R.drawable.arrow_down_icon),
                contentDescription = null,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            for (choice in listOf(null) + platforms) {
                DropdownMenuItem(
                    text = { Text(text = choice ?: ALL_PLATFORMS) },
                    onClick = {
                        onChange(choice)
                        expanded = false
                    },
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlatformFilterPreview() {
    GamingHubMobileTheme {
        PlatformFilter(
            platforms = sampleGames().platformNames(),
            selected = null,
            onChange = {},
        )
    }
}
