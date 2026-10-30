package diy.aaps.app.smshelper.ui.compose.devices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.aaps.app.smshelper.R
import diy.aaps.app.smshelper.ui.theme.AAPSSMSHelperTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceEditorScreen(
    viewModel: DeviceEditorViewModel = hiltViewModel(),
    onEnterQrScan: () -> Unit = {},
    onBack: () -> Unit = {},
) {
    val deviceName by viewModel.deviceName.collectAsState()
    val phoneNumber by viewModel.phoneNumber.collectAsState()
    val pin by viewModel.pin.collectAsState()

    DeviceEditorContent(
        modifier = Modifier,
        deviceName = deviceName,
        onDeviceNameChanged = viewModel::updateDeviceName,
        phoneNumber = phoneNumber,
        onPhoneNumberChanged = viewModel::updatePhoneNumber,
        pin = pin,
        onPinChanged = viewModel::updatePin,
        secret = "",
        onEnterQrScan = onEnterQrScan,
        onSave = {
            viewModel.save()
            onBack()
        }
    )
}

@Composable
private fun DeviceEditorContent(
    modifier: Modifier = Modifier,
    deviceName: String = "设备名字",
    onDeviceNameChanged: (String) -> Unit = {},
    phoneNumber: String = "13112345678",
    onPhoneNumberChanged: (String) -> Unit = {},
    pin: String = "1234",
    onPinChanged: (String) -> Unit = {},
    secret: String = "secret",
    onSecretChanged: (String) -> Unit = {},
    onEnterQrScan: () -> Unit = {},
    onSave: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        CommonEditor(
            title = "设备名称",
            hint = "请输入设备名称",
            value = deviceName,
            onValueChange = onDeviceNameChanged
        )
        Spacer(modifier = Modifier.height(16.dp))

        CommonEditor(
            title = "手机号",
            hint = "请输入手机号",
            value = phoneNumber,
            onValueChange = onPhoneNumberChanged,
            keyOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Phone
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        CommonEditor(
            title = "PIN",
            hint = "请输入PIN",
            value = pin,
            onValueChange = onPinChanged,
            keyOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        Column(
            modifier = modifier.fillMaxWidth()
        ) {
            Text(text = "secret")
            Spacer(modifier = Modifier.height(4.dp))
            Row {
                TextField(
                    modifier = Modifier.weight(1.0f),
                    value = secret,
                    onValueChange = onSecretChanged,
                    singleLine = true,
                    placeholder = { Text(text = "请输入secret") },
                    keyboardOptions = KeyboardOptions.Default
                )

                IconButton(
                    modifier = Modifier
                        .width(64.dp)
                        .align(alignment = Alignment.CenterVertically),
                    onClick = onEnterQrScan
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_qr_scan),
                        contentDescription = null
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1.0f))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onSave
        ) {
            Text(text = "保存")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
private fun PreviewDeviceEditorContent() {
    AAPSSMSHelperTheme() {
        Column {
            CenterAlignedTopAppBar(title = { Text(text = "设备编辑") })
            DeviceEditorContent()
        }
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
private fun PreviewCommonEditor() {
    CommonEditor()
}