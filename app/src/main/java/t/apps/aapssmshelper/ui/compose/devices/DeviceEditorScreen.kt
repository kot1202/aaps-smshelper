package t.apps.aapssmshelper.ui.compose.devices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import t.apps.aapssmshelper.ui.theme.AAPSSMSHelperTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceEditorScreen(
    viewModel: DeviceEditorViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val deviceName by viewModel.deviceName.collectAsState()
    val phoneNumber by viewModel.phoneNumber.collectAsState()
    val pin by viewModel.pin.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        CommonEditor(
            title = "设备名称",
            hint = "请输入设备名称",
            value = deviceName,
            onValueChange = {
                viewModel.updateDeviceName(it)
            }
        )
        Spacer(modifier = Modifier.height(16.dp))

        CommonEditor(
            title = "手机号",
            hint = "请输入手机号",
            value = phoneNumber,
            onValueChange = {
                viewModel.updatePhoneNumber(it)
            },
            keyOptions = KeyboardOptions.Default.copy(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        CommonEditor(
            title = "PIN",
            hint = "请输入PIN",
            value = pin,
            onValueChange = {
                viewModel.updatePin(it)
            },
            keyOptions = KeyboardOptions.Default.copy(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.weight(1.0f))

        Button(modifier = Modifier.fillMaxWidth(), onClick = {
            viewModel.save()
            onBack()
        }) {
            Text(text = "保存")
        }
    }
}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
private fun DeviceEditorScreenPreview() {
    AAPSSMSHelperTheme() {
        DeviceEditorScreen()
    }
}

// =========================================== 通用文本框 ===========================================
@Composable
private fun CommonEditor(
    modifier: Modifier = Modifier,
    title: String = "这是标题",
    hint: String = "请输入",
    value: String = "",
    onValueChange: (String) -> Unit = {},
    keyOptions: KeyboardOptions = KeyboardOptions.Default
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(text = title)
        Spacer(modifier = Modifier.height(4.dp))
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = { Text(text = hint) },
            keyboardOptions = keyOptions
        )
    }
}

@Composable
@Preview(
    showBackground = true,
)
private fun CommonEditorPreview() {
    CommonEditor()
}