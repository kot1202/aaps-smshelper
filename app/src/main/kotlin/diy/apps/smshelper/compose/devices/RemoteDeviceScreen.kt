package diy.apps.smshelper.compose.devices

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.ui.widget.CircularSolidProgress
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds


@Composable
fun RemoteDeviceScreen(
    onAdd: () -> Unit,
    onEdit: (Int) -> Unit,
    viewModel: RemoteDeviceViewModel = hiltViewModel(),
) {
    val items = viewModel.items.collectAsState()


    // TODO 连续点击两次返回按键则返回

    RemoteDeviceContent(
        items = items.value,
        onAdd = onAdd,
        onEdit = {
            onEdit(it.entity.id)
        },
        onDelete = {
            viewModel.delete(it)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RemoteDeviceContent(
    items: List<RemoteDevice>,
    onAdd: () -> Unit,
    onEdit: (RemoteDevice) -> Unit,
    onDelete: (RemoteDevice) -> Unit
) {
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
            onItemClick = onEdit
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
            onDelete = {}
        )
    }
}

// ================================== 设备列表 ================================
@Composable
private fun RemoteDeviceList(
    modifier: Modifier = Modifier,
    items: List<RemoteDevice>,
    onItemClick: (RemoteDevice) -> Unit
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
                onClickCard = onItemClick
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
            onItemClick = {}
        )
    }
}

// ================================== 设备条目 ================================

@Composable
private fun RemoteDeviceCard(
    modifier: Modifier = Modifier,
    remoteDevice: RemoteDevice,
    progress: Float,
    onClickCard: (RemoteDevice) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        onClick = { onClickCard(remoteDevice) }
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
                Text(
                    text = remoteDevice.pin,
                    fontSize = 14.sp,
                )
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
            onClickCard = {}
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