package com.example.componentkitapp.ui.component


import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkitapp.ui.theme.ComponentKitAppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    ComponentKitAppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    ComponentKitAppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                KitTextField(value = "Juan", onValueChange = {}, label = "Your name")
                KitTextField(
                    value = "A very long name that is too long",
                    onValueChange = {},
                    label = "Your name",
                    errorMessage = "Maximum 20 characters"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    ComponentKitAppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Status.entries.forEach { StatusChip(it) }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    ComponentKitAppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                KitCard(
                    title = "Collapsed",
                    subtitle = "Tap to see details",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Pending) }
                ) { Text("Hidden details") }
                KitCard(
                    title = "Expanded",
                    subtitle = "Details visible",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Active) }
                ) { Text("Here are the details.") }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    ComponentKitAppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                KitSearchBar(query = "", onQueryChange = {})
                KitSearchBar(query = "compose", onQueryChange = {})
            }
        }
    }
}