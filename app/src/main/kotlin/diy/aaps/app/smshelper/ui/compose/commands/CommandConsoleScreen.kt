package diy.aaps.app.smshelper.ui.compose.commands

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import diy.aaps.app.smshelper.domain.Command
import diy.aaps.app.smshelper.ui.theme.AAPSSMSHelperTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommandConsoleScreen(
    command: Command
) {
    CommandConsoleContent()
}

@Composable
private fun CommandConsoleContent() {
    Text(text = "命令控制台")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
private fun PreviewCommandConsoleContent() {
    AAPSSMSHelperTheme {
        Column {
            CenterAlignedTopAppBar(title = { Text(text = "命令控制台") })
            CommandConsoleContent()
        }
    }
}

// ========================================== 命令控制台 ===========================================