package t.apps.aapssmshelper.ui.compose.commands

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun CommandsScreen(
    viewModel: CommandsViewModel = hiltViewModel()
) {
    Text("this commands screen")
}