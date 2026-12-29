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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import ch.bitminded.gaminghub.mobile.ui.theme.GamingHubMobileTheme

@Composable
fun SearchBox(state: TextFieldState, modifier: Modifier = Modifier) {
    val focusManager = LocalFocusManager.current
    var isFocused by remember { mutableStateOf(false) }
    var wantsKeyboard by remember { mutableStateOf(false) }

    OutlinedTextField(
        state = state,
        modifier = modifier
            .onFocusChanged {
                isFocused = it.isFocused
                if (!it.isFocused) {
                    wantsKeyboard = false
                }
            }
            .onKeyEvent {
                if (isFocused && !wantsKeyboard && it.type == KeyEventType.KeyDown && it.key == Key.ButtonA) {
                    wantsKeyboard = true
                    true
                } else {
                    false
                }
            },
        placeholder = { Text(text = "Search") },
        lineLimits = TextFieldLineLimits.SingleLine,
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search,
            showKeyboardOnFocus = wantsKeyboard,
        ),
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
