package diy.aaps.app.smshelper.ui.compose.devices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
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
import diy.aaps.app.smshelper.domain.Device
import diy.aaps.app.smshelper.ui.theme.AAPSSMSHelperTheme
import diy.aaps.app.smshelper.ui.widget.CircularSolidProgress

@Composable
fun DevicesScreen(
    viewModel: DevicesViewModel = hiltViewModel()
) {
    val devices by viewModel.devices.collectAsState()
    DevicesContent(items = devices)
}

// ======================================= 设备列表 =======================================

@Composable
internal fun DevicesContent(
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
)
internal fun PreviewDevicesContent() {
    AAPSSMSHelperTheme() {
        Column {
            CenterAlignedTopAppBar(title = { Text(text = "设备列表") })
            DevicesContent(
                items = List(10) { mockDevice(it.toString()) },
            )
        }
    }
}

// ======================================= 设备条目 =======================================

@Composable
internal fun DeviceItem(
    modifier: Modifier = Modifier,
    progress: Float = 0.5f,
    item: Device = Device(),
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Column {
                Text(
                    text = item.name,
                    fontSize = 24.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = item.phone,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Text(
                        text = item.phone,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "(${item.pin})",
                        fontSize = 16.sp,
                        color = Color.Green
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1.0f))

            CircularSolidProgress(
                progress = progress,
                modifier = Modifier
                    .width(42.dp)
                    .height(42.dp)
                    .align(Alignment.CenterVertically),
                progressColor = MaterialTheme.colorScheme.primary,
                backgroundColor = MaterialTheme.colorScheme.surfaceVariant,
            )
        }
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
