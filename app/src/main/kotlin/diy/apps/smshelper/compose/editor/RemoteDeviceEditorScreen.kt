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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun RemoteDeviceEditorScreen(
    onBack: () -> Unit,
) {
    
    RemoteDeviceEditorContent(
        onBack = onBack,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RemoteDeviceEditorContent(
    onBack: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "远程设备编辑") },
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
                        onClick = onBack,
                        enabled = false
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
            RemoteDeviceEditor()
        }
    }
}

@Composable
@Preview
private fun PreviewRemoteDeviceEditorContent() {
    AppTheme {
        RemoteDeviceEditorContent()
    }
}

// ============================== 编辑器
@Composable
private fun RemoteDeviceEditor() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(horizontal = 16.dp)
    ) {
        EditText(
            title = "设备名称",
            value = ""
        ) {

        }

        Spacer(
            modifier = Modifier.padding(vertical = 8.dp)
        )

        EditText(
            title = "手机号码",
            value = ""
        ) {

        }

        Spacer(
            modifier = Modifier.padding(vertical = 8.dp)
        )

        EditText(
            title = "PIN",
            value = ""
        ) {

        }

        Spacer(
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth()
        ) {
            TextField(
                modifier = Modifier.weight(1.0f),
                label = { Text("二维码") },
                value = "",
                onValueChange = {},
            )

            IconButton(
                modifier = Modifier
                    .size(54.dp),
                onClick = {
                    // TODO 弹出扫描二维码界面。
                }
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
        RemoteDeviceEditor()
    }
}

// ============================ 输入框 ================================
@Composable
private fun EditText(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    onValueChange: (String) -> Unit = {}
) {
    TextField(
        modifier = Modifier.fillMaxWidth(),
        value = "",
        onValueChange = {},
        singleLine = true,
        isError = true,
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
            value = ""
        )
    }
}