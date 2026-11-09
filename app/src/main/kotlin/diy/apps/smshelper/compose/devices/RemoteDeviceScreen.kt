package diy.apps.smshelper.compose.devices

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.ui.widget.CircularSolidProgress
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds


@Composable
fun RemoteDeviceScreen(
    viewModel: RemoteDeviceViewModel = hiltViewModel(),
    onAdd: () -> Unit,
    onEdit: (Int) -> Unit,
    onCommands: (Int) -> Unit,
) {
    val items = viewModel.items.collectAsState()

    RemoteDeviceContent(
        items = items.value,
        onAdd = onAdd,
        onEdit = {
            onEdit(it.entity.id)
        },
        onDelete = {
            viewModel.delete(it)
        },
        onEnterCommands = {
            onCommands(it.entity.id)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RemoteDeviceContent(
    items: List<RemoteDevice>,
    onAdd: () -> Unit,
    onEdit: (RemoteDevice) -> Unit,
    onDelete: (RemoteDevice) -> Unit,
    onEnterCommands: (RemoteDevice) -> Unit,
) {
    val selectedItem = remember { mutableStateOf<RemoteDevice?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "远程设备") },
                actions = {
                    IconButton(onClick = onAdd) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Localized description"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        RemoteDeviceList(
            modifier = Modifier.padding(innerPadding),
            items = items,
            onItemClick = onEnterCommands,
            onItemLongClick = {
                selectedItem.value = it
            }
        )
    }

    // 底部对话框
    if (null != selectedItem.value) {
        OptionsDialog(
            onDelete = {
                val item = selectedItem.value!!
                selectedItem.value = null
                onDelete(item)
            },
            onEdit = {
                val item = selectedItem.value!!
                selectedItem.value = null
                onEdit(item)
            },
            onDismiss = {
                selectedItem.value = null
            }
        )
    }
}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    widthDp = 393,
    heightDp = 851,
)
private fun PreviewRemoteDeviceContent() {
    AppTheme {
        RemoteDeviceContent(
            items = mockRemoteDevices(),
            onAdd = {},
            onEdit = {},
            onDelete = {},
            onEnterCommands = {}
        )
    }
}

// ================================== 设备列表 ================================
@Composable
private fun RemoteDeviceList(
    modifier: Modifier = Modifier,
    items: List<RemoteDevice>,
    onItemClick: (RemoteDevice) -> Unit,
    onItemLongClick: (RemoteDevice) -> Unit,
) {
    var commonProgress by remember { mutableFloatStateOf(mathProgress()) }
    LaunchedEffect("common_progress") {
        while (true) {
            val current = mathProgress()
            commonProgress = current
            delay(100.milliseconds)
        }
    }

    LazyColumn(modifier) {
        items(items) { item ->
            RemoteDeviceCard(
                remoteDevice = item,
                progress = commonProgress,
                onClickCard = onItemClick,
                onLongClickCard = onItemLongClick,
            )
        }
    }
}

@Composable
@Preview(
    showBackground = true,
    widthDp = 393,
    heightDp = 851,
)
private fun PreviewRemoteDeviceList() {
    AppTheme {
        RemoteDeviceList(
            items = mockRemoteDevices(),
            onItemClick = {},
            onItemLongClick = {},
        )
    }
}

// ================================== 设备条目 ================================

@Composable
private fun RemoteDeviceCard(
    modifier: Modifier = Modifier,
    remoteDevice: RemoteDevice,
    progress: Float,
    onClickCard: (RemoteDevice) -> Unit,
    onLongClickCard: (RemoteDevice) -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .combinedClickable(
                onClick = { onClickCard(remoteDevice) },
                onLongClick = { onLongClickCard(remoteDevice) },
            ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Column {
                Text(
                    text = remoteDevice.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = remoteDevice.phone,
                    fontSize = 16.sp,
                )
                Row() {
                    Text(
                        text = remoteDevice.code,
                        fontSize = 16.sp,
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "(${remoteDevice.pin})",
                        fontSize = 14.sp,
                        color = Color.Magenta
                    )
                }
            }

            CircularSolidProgress(
                modifier = Modifier
                    .size(48.dp)
                    .align(Alignment.CenterEnd),
                progress = progress
            )
        }
    }
}

@Composable
@Preview
private fun PreviewRemoteDeviceCard() {
    AppTheme {
        RemoteDeviceCard(
            remoteDevice = mockRemoteDevice(),
            progress = mathProgress(),
            onClickCard = {},
            onLongClickCard = {},
        )
    }
}

// ============================ 底部对话框
@Composable
private fun OptionsDialog(
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
        )
    ) {
        OptionsDialogContent(
            onDelete = onDelete,
            onEdit = onEdit,
            onCancel = onDismiss
        )
    }
}

@Composable
private fun OptionsDialogContent(
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onCancel: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                text = "操作？"
            )

            Spacer(Modifier.height(16.dp))

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onDelete,
            ) {
                Text("删除")
            }

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onEdit
            ) {
                Text("修改")
            }

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onCancel
            ) {
                Text("取消")
            }
        }
    }
}

@Composable
@Preview
private fun PreviewOptionsDialog() {
    AppTheme() {
        OptionsDialogContent(
            onDelete = {},
            onEdit = {},
            onCancel = {}
        )
    }
}


private fun mathProgress(): Float {
    return (System.currentTimeMillis() % 30000).toFloat() / 30000f
}

private fun mockRemoteDevices() = List(10) {
    RemoteDevice(
        entity = RemoteDeviceEntity(
            id = it,
            name = "Test$it",
            phone = "1234567890",
            pin = "258",
            secret = "secret"
        )
    )
}

private fun mockRemoteDevice() = RemoteDevice(
    entity = RemoteDeviceEntity(
        id = 1,
        name = "Test",
        phone = "1234567890",
        pin = "258",
        secret = "secret"
    )
)