package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun MessageScreen(
    message: String,
    button: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = message)
        Button(onClick = onClick) {
            Text(text = button)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MessageScreenPreview() {
    GamingHubMobileTheme {
        MessageScreen(
            message = "Gaming Hub needs access to your files to find your games.",
            button = "Allow access",
            onClick = {}
        )
    }
}
