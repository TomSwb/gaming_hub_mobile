package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

private const val ALL_PLATFORMS = "All platforms"
private val FILTER_WIDTH = 140.dp
private val FILTER_PADDING = PaddingValues(horizontal = 14.dp)

@Composable
fun PlatformFilter(
    platforms: List<String>,
    selected: String?,
    onChange: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val maxHeight = LocalWindowInfo.current.containerDpSize.height / 2

    Box(modifier = modifier) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.width(FILTER_WIDTH),
            contentPadding = FILTER_PADDING,
        ) {
            Text(
                text = selected ?: ALL_PLATFORMS,
                modifier = Modifier.weight(1f)
            )
            Icon(
                painter = painterResource(R.drawable.arrow_down_icon),
                contentDescription = null,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.width(FILTER_WIDTH).heightIn(max = maxHeight),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            for (choice in listOf(null) + platforms) {
                DropdownMenuItem(
                    text = { Text(text = choice ?: ALL_PLATFORMS) },
                    onClick = {
                        onChange(choice)
                        expanded = false
                    },
                    contentPadding = FILTER_PADDING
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
