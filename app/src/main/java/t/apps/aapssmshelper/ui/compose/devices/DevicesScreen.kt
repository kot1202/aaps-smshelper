package t.apps.aapssmshelper.ui.compose.devices

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.coroutines.delay
import t.apps.aapssmshelper.domain.Device
import t.apps.aapssmshelper.ui.theme.AAPSSMSHelperTheme
import t.apps.aapssmshelper.ui.widget.CircularSolidProgress

@Composable
fun DevicesScreen(
    viewModel: DevicesViewModel = hiltViewModel()
) {
    val devices by viewModel.devices.collectAsState()
    DeviceList(items = devices)
}

// ======================================= 设备列表 =======================================

@Composable
internal fun DeviceList(
    modifier: Modifier = Modifier,
    items: List<Device> = emptyList()
) {
    var progress by remember { mutableFloatStateOf(getProgress()) }
    LaunchedEffect("progress") {
        while (true) {
            val current = getProgress()
            progress = current
            delay(100)
        }
    }

    LazyColumn(modifier = modifier) {
        items(items) { item ->
            DeviceItem(
                item = item,
                progress = progress
            )
        }
    }
}

@Composable
@Preview
internal fun PreviewDeviceList() {
    AAPSSMSHelperTheme() {
        DeviceList(
            items = List(10) { mockDevice(it.toString()) },
        )
    }
}

// ======================================= 设备条目 =======================================

@Composable
internal fun DeviceItem(
    modifier: Modifier = Modifier,
    progress: Float = 0.5f,
    item: Device = Device(),
) {
    Column {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
        ) {
            Column {
                Text(
                    text = item.name,
                    fontSize = 32.sp
                )
                Text(
                    text = item.phone,
                    fontSize = 16.sp
                )
            }

            CircularSolidProgress(
                progress = progress,
                modifier = Modifier
                    .width(42.dp)
                    .height(42.dp)
                    .align(Alignment.CenterEnd),
                progressColor = MaterialTheme.colorScheme.primary,
                backgroundColor = MaterialTheme.colorScheme.surfaceVariant,
            )
        }

        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(0xFFDADADA))
        )
    }
}

@Composable
@Preview
internal fun PreviewDeviceItem() {
    AAPSSMSHelperTheme() {
        DeviceItem(
            item = mockDevice()
        )
    }
}

private fun mockDevice(index: String = ""): Device {
    return Device(
        name = "设备 $index",
        phone = "13112345678"
    )
}

private fun getProgress(): Float {
    return (System.currentTimeMillis() % 30000).toFloat() / 30000f
}
