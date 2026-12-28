package ch.bitminded.gaminghub.mobile

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun SearchBox(state: TextFieldState, modifier: Modifier = Modifier) {
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        state = state,
        modifier = modifier,
        placeholder = { Text(text = "Search") },
        lineLimits = TextFieldLineLimits.SingleLine,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        onKeyboardAction = { focusManager.clearFocus() },
        trailingIcon = {
            if (state.text.isNotEmpty()) {
                IconButton(onClick = { state.clearText() }) {
                    Icon(
                        painter = painterResource(R.drawable.close_icon),
                        contentDescription = "Clear the search",
                    )
                }
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun SearchBoxPreview() {
    GamingHubMobileTheme {
        SearchBox(state = rememberTextFieldState())
    }
}
