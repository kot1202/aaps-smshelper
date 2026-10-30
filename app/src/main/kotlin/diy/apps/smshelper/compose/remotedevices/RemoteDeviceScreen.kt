package diy.apps.smshelper.compose.remotedevices

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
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


@Composable
fun RemoteDeviceScreen(
    viewModel: RemoteDeviceViewModel = hiltViewModel()
) {
    val items = viewModel.items.collectAsState(initial = emptyList())

    Scaffold { innerPadding ->
        RemoteDeviceList(
            modifier = Modifier.padding(innerPadding),
            items = items.value,

            )
    }
}

// ================================== 设备列表 ================================
@Composable
private fun RemoteDeviceList(
    modifier: Modifier = Modifier,
    items: List<RemoteDevice> = emptyList(),
    onItemClick: (RemoteDevice) -> Unit = {}
) {
    var commonProgress by remember { mutableFloatStateOf(mathProgress()) }
    LaunchedEffect("common_progress") {
        while (true) {
            val current = mathProgress()
            commonProgress = current
            delay(100)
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
    widthDp = 360,
    heightDp = 640,
)
private fun PreviewRemoteDeviceList() {
    AppTheme {
        RemoteDeviceList(
            items = List(10) { it ->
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
        )
    }
}

// ================================== 设备条目 ================================

@Composable
private fun RemoteDeviceCard(
    modifier: Modifier = Modifier,
    remoteDevice: RemoteDevice,
    progress: Float = 0.5f,
    onClickCard: (RemoteDevice) -> Unit = { }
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
            remoteDevice = RemoteDevice(
                entity = RemoteDeviceEntity(
                    id = 1,
                    name = "Test",
                    phone = "1234567890",
                    pin = "258",
                    secret = "secret"
                )
            )
        )
    }
}



private fun mathProgress(): Float {
    return (System.currentTimeMillis() % 30000).toFloat() / 30000f
}