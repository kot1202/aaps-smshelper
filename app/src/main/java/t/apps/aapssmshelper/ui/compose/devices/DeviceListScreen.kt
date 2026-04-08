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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import t.apps.aapssmshelper.domain.RemoteDevice
import t.apps.aapssmshelper.ui.theme.AAPSSMSHelperTheme

@Composable
fun DeviceListScreen(
    modifier: Modifier = Modifier,
    viewModel: DeviceListViewModel = hiltViewModel()
) {

}

@Composable
internal fun DeviceList(
    modifier: Modifier = Modifier,
    items: List<RemoteDevice> = emptyList()
) {
    LazyColumn(modifier = modifier) {
        items(items) { item ->
            DeviceItem(item = item)
        }
    }
}

@Composable
internal fun DeviceItem(
    modifier: Modifier = Modifier,
    currentProgress: Float = 0.5f,
    item: RemoteDevice = RemoteDevice(),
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
                    text = item.code,
                    fontSize = 16.sp
                )
            }

            CircularProgressIndicator(
                progress = { currentProgress },
                modifier = Modifier
                    .width(42.dp)
                    .align(Alignment.CenterEnd),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                strokeWidth = 6.dp,
                gapSize = 0.dp,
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
            item = RemoteDevice(
                name = "Device Name",
                code = "123456"
            )
        )
    }
}

@Composable
@Preview
internal fun PreviewDeviceList() {
    AAPSSMSHelperTheme() {
        DeviceList(
            items = listOf(
                RemoteDevice(),
                RemoteDevice(),
                RemoteDevice(),
                RemoteDevice(),
                RemoteDevice(),
            )
        )
    }
}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
internal fun PreviewDeviceListScreen() {
    AAPSSMSHelperTheme() {
        DeviceListScreen()
    }
}