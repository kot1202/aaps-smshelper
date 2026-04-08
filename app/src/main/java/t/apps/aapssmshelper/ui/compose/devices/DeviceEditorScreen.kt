package t.apps.aapssmshelper.ui.compose.devices

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceEditorScreen(

) {
    Column {
        CenterAlignedTopAppBar(
            title = {
                Text(text = "编辑设备")
            }
        )
    }
}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
private fun DeviceEditorScreenPreview() {
    DeviceEditorScreen()
}