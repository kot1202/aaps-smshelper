package t.apps.aapssmshelper.ui.compose.commands

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import t.apps.aapssmshelper.domain.Command

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommandConsoleScreen(
    command: Command
) {
    Text(text = command.name)
}