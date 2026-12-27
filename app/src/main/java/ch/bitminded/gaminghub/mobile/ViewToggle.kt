package ch.bitminded.gaminghub.mobile

import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

enum class LibraryView(val label: String) {
    LIST("List"),
    GRID("Grid"),
}

@Composable
fun ViewToggle(
    view: LibraryView,
    onChange: (LibraryView) -> Unit,
    modifier: Modifier = Modifier,
) {
    SingleChoiceSegmentedButtonRow(modifier = modifier) {
        LibraryView.entries.forEachIndexed { index, choice ->
            SegmentedButton(
                selected = choice == view,
                onClick = { onChange(choice) },
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = LibraryView.entries.size,
                ),
                label = { Text(text = choice.label) },
            )
        }
    }
}
