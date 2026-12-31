package diy.apps.smshelper.compose.devices

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.R
import diy.apps.smshelper.compose.dialog.OkCancelDialog
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.ui.widget.*
import kotlinx.coroutines.delay
import diy.apps.smshelper.ui.preview.PreviewSamples
import diy.apps.smshelper.ui.preview.ScreenPreview
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun RemoteDeviceScreen(
    viewModel: RemoteDeviceViewModel = hiltViewModel(),
    onAdd: () -> Unit,
    onEdit: (Int) -> Unit,
    onCommands: (Int) -> Unit,
) {
    val devices by viewModel.items.collectAsState()
    DevicesContent(devices, onAdd, onEdit, onCommands, viewModel::delete) { CodeRow(it) }
}

@Composable
private fun DevicesContent(
    devices: List<RemoteDevice>?,
    onAdd: () -> Unit,
    onEdit: (Int) -> Unit,
    onCommands: (Int) -> Unit,
    onDelete: (RemoteDevice) -> Unit,
    codeRow: @Composable (RemoteDevice) -> Unit
) {
    var deleting by rememberSaveable { mutableStateOf<Int?>(null) }
    Page(R.string.devices, bottom = {
        Action(R.string.add_device, icon = R.drawable.ic_added, click = onAdd)
    }) { modifier ->
        val list = devices
        when {
            list == null -> Box(modifier, contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            list.isEmpty() -> Column(modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Glyph(R.drawable.line_empty, modifier = Modifier.size(Space.emptyArt))
                HeadingText(R.string.empty_title)
                Spacer(Modifier.height(Space.small))
                Hint(stringResource(R.string.empty_hint))
            }
            else -> LazyColumn(modifier, verticalArrangement = Arrangement.spacedBy(Space.page),
                contentPadding = PaddingValues(vertical = Space.small)) {
                items(list, key = { it.entity.id }) { device ->
                    val id = device.entity.id
                    Panel {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            DeviceName(device)
                            IconButton(onClick = { onEdit(id) }) { Glyph(R.drawable.line_edit, R.string.edit_device) }
                            IconButton(onClick = { deleting = id }) {
                                Glyph(R.drawable.line_delete, R.string.delete_device, tint = colors.error)
                            }
                        }
                        codeRow(device)
                        HorizontalDivider()
                        ChoiceRow(R.string.choose_command) { onCommands(id) }
                    }
                }
            }
        }
    }
    devices?.firstOrNull { it.entity.id == deleting }?.let { device ->
        OkCancelDialog(
            title = stringResource(R.string.delete_device),
            message = stringResource(R.string.delete_prompt, device.name),
            onDismiss = { deleting = null },
            onConfirm = {
                deleting = null
                onDelete(device)
            },
            destructive = true
        )
    }
}

@Composable
private fun CodeRow(device: RemoteDevice) {
    val seconds by produceState(System.currentTimeMillis() / 1000L) {
        while (true) {
            value = System.currentTimeMillis() / 1000L
            delay(1000L - System.currentTimeMillis() % 1000L)
        }
    }
    val remaining = (30 - seconds % 30).toInt()
    val code = remember(device, seconds / 30) { runCatching { device.code }.getOrNull() }
    if (code == null) {
        Hint(stringResource(R.string.invalid_secret), true)
        return
    }
    CodeDisplay(code, remaining)
}

@Composable
private fun CodeDisplay(code: String, remaining: Int) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(code.chunked(3).joinToString(" "), Modifier.weight(1f), color = colors.primary,
            style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Box(Modifier.size(Space.counter), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(progress = { remaining / 30f }, modifier = Modifier.fillMaxSize(),
                trackColor = colors.primaryContainer, strokeWidth = 3.dp)
            Text(stringResource(R.string.seconds_left, remaining), style = MaterialTheme.typography.labelMedium)
        }
    }
}

@ScreenPreview
@Composable
private fun PreviewDevices() {
    AppTheme {
        DevicesContent(PreviewSamples.devices, {}, {}, {}, {}) {
            if (it.entity.id == 1) CodeDisplay("382614", 24) else CodeDisplay("706295", 24)
        }
    }
}

@ScreenPreview
@Composable
private fun PreviewEmptyDevices() {
    AppTheme { DevicesContent(emptyList(), {}, {}, {}, {}) {} }
}
