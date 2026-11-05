package diy.apps.smshelper.compose.editor

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun RemoteDeviceEditorScreen(
    editorViewModel: RemoteDeviceEditorViewModel,
    onClickQrScan: () -> Unit,
    onSaved: () -> Unit,
    onBack: () -> Unit,
) {

    val name = editorViewModel.name.collectAsState()
    val phone = editorViewModel.phone.collectAsState()
    val pin = editorViewModel.pin.collectAsState()
    val secret = editorViewModel.secret.collectAsState()
    val nameError = editorViewModel.nameError.collectAsState()
    val phoneError = editorViewModel.phoneError.collectAsState()
    val pinError = editorViewModel.pinError.collectAsState()
    val secretError = editorViewModel.secretError.collectAsState()
    val canSaved = editorViewModel.canSaved.collectAsState()

    RemoteDeviceEditorContent(
        name = name.value,
        phone = phone.value,
        pin = pin.value,
        secret = secret.value,
        canSaved = canSaved.value,
        nameError = nameError.value,
        phoneError = phoneError.value,
        pinError = pinError.value,
        secretError = secretError.value,
        onNameChanged = { editorViewModel.inputName(it) },
        onPhoneChanged = { editorViewModel.inputPhone(it) },
        onPinChanged = { editorViewModel.inputPin(it) },
        onSecretChanged = { editorViewModel.inputSecret(it) },
        onClickQrScan = onClickQrScan,
        onSave = {
            editorViewModel.save()
            // 需要清理吗？
            onSaved()
        },
        onBack = onBack,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RemoteDeviceEditorContent(
    name: String,
    phone: String,
    pin: String,
    secret: String,
    canSaved: Boolean,
    nameError: Boolean,
    phoneError: Boolean,
    pinError: Boolean,
    secretError: Boolean,
    onNameChanged: (String) -> Unit,
    onPhoneChanged: (String) -> Unit,
    onPinChanged: (String) -> Unit,
    onSecretChanged: (String) -> Unit,
    onClickQrScan: () -> Unit,
    onBack: () -> Unit,
    onSave: () -> Unit,
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "编辑设备") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "退出编辑"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = onSave,
                        enabled = canSaved
                    ) {
                        Icon(
                            imageVector = Icons.Default.Done,
                            contentDescription = "保存"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            RemoteDeviceEditor(
                name = name,
                phone = phone,
                pin = pin,
                secret = secret,
                nameError = nameError,
                phoneError = phoneError,
                pinError = pinError,
                secretError = secretError,
                onNameChanged = onNameChanged,
                onPhoneChanged = onPhoneChanged,
                onPinChanged = onPinChanged,
                onSecretChanged = onSecretChanged,
                onClickQrScan = onClickQrScan
            )
        }
    }
}

@Composable
@Preview
private fun PreviewRemoteDeviceEditorContent() {
    AppTheme {
        RemoteDeviceEditorContent(
            name = "Test",
            phone = "1234567890",
            pin = "258",
            secret = "secret",
            nameError = true,
            phoneError = true,
            pinError = true,
            secretError = true,
            canSaved = true,
            onNameChanged = {},
            onPhoneChanged = {},
            onPinChanged = {},
            onSecretChanged = {},
            onClickQrScan = {},
            onBack = {},
            onSave = {}
        )
    }
}

// ============================== 编辑器
@Composable
private fun RemoteDeviceEditor(
    name: String,
    phone: String,
    pin: String,
    secret: String,
    nameError: Boolean,
    phoneError: Boolean,
    pinError: Boolean,
    secretError: Boolean,
    onNameChanged: (String) -> Unit,
    onPhoneChanged: (String) -> Unit,
    onPinChanged: (String) -> Unit,
    onSecretChanged: (String) -> Unit,
    onClickQrScan: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 16.dp)
    ) {
        EditText(
            title = "设备名称",
            value = name,
            error = nameError,
            onValueChange = onNameChanged
        )

        Spacer(modifier = Modifier.padding(vertical = 8.dp))

        EditText(
            title = "手机号码",
            value = phone,
            error = phoneError,
            onValueChange = onPhoneChanged
        )

        Spacer(modifier = Modifier.padding(vertical = 8.dp))

        EditText(
            title = "PIN",
            value = pin,
            error = pinError,
            onValueChange = onPinChanged
        )

        Spacer(modifier = Modifier.padding(vertical = 8.dp))

        Row(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth()
        ) {
            TextField(
                modifier = Modifier.weight(1.0f),
                label = { Text("二维码") },
                value = secret,
                isError = secretError,
                onValueChange = onSecretChanged,
            )

            IconButton(
                modifier = Modifier
                    .size(54.dp),
                onClick = onClickQrScan
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_qr_scan),
                    contentDescription = "扫码",
                )
            }
        }
    }
}

@Composable
@Preview(
    showBackground = true,
)
private fun PreviewRemoteDeviceEditor() {
    AppTheme() {
        RemoteDeviceEditor(
            name = "Test",
            phone = "1234567890",
            pin = "258",
            secret = "secret",
            nameError = true,
            phoneError = true,
            pinError = true,
            secretError = true,
            onNameChanged = {},
            onPhoneChanged = {},
            onPinChanged = {},
            onSecretChanged = {},
            onClickQrScan = {},
        )
    }
}

// ============================ 输入框 ================================
@Composable
private fun EditText(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    error: Boolean,
    onValueChange: (String) -> Unit,
) {
    TextField(
        modifier = Modifier.fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        isError = error,
        label = {
            Text(text = title)
        },
    )
}

@Composable
@Preview(
    showBackground = true,
)
private fun PreviewEditText() {
    AppTheme() {
        EditText(
            title = "设备名称",
            value = "",
            onValueChange = {},
            error = true
        )
    }
}