package diy.apps.smshelper.compose.commands

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.R
import diy.apps.smshelper.compose.console.openAuthentication
import diy.apps.smshelper.domain.Command
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.ui.preview.PreviewSamples
import diy.apps.smshelper.ui.preview.ScreenPreview
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.ui.widget.*

internal fun commandIcon(keyword: String) = when (keyword.substringBefore(' ')) {
    "CAL", "BG", "BOLUS" -> R.drawable.line_drop
    "PUMP" -> R.drawable.line_pump
    "LOOP" -> R.drawable.line_loop
    "CARBS" -> R.drawable.line_meal
    "TARGET" -> R.drawable.line_target
    "PROFILE", "BASAL" -> R.drawable.line_profile
    "EXTENDED" -> R.drawable.line_timer
    else -> R.drawable.line_sms
}

private fun group(keyword: String) = when (keyword.substringBefore(' ')) {
    "BG", "CAL" -> R.string.group_cgm
    "PUMP" -> R.string.group_pump
    "BASAL" -> R.string.group_basal
    "LOOP" -> R.string.group_loop
    "BOLUS", "CARBS", "EXTENDED" -> R.string.group_insulin
    "PROFILE" -> R.string.group_profile
    "TARGET" -> R.string.group_target
    else -> R.string.group_more
}

@Composable
fun CommandsScreen(
    deviceId: Int,
    onBack: () -> Unit,
    onCommand: (Int, Command) -> Unit,
    viewModel: CommandsViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val devices by viewModel.devices.collectAsState()
    CommandsContent(deviceId, devices, viewModel.commands, onBack, onCommand, context::openAuthentication)
}

@Composable
private fun CommandsContent(
    deviceId: Int, devices: List<RemoteDevice>?, available: List<Command>,
    onBack: () -> Unit, onCommand: (Int, Command) -> Unit, authenticate: (RemoteDevice) -> Unit
) {
    var selected by rememberSaveable(deviceId) { mutableIntStateOf(deviceId) }
    val device = devices?.firstOrNull { it.entity.id == selected }
    var expanded by remember { mutableStateOf(false) }
    val groups = remember(available) { available.groupBy { group(it.entity.command) } }
    Page(R.string.choose_command, onBack) { modifier ->
        Column(modifier, verticalArrangement = Arrangement.spacedBy(Space.small)) {
            Box {
                FilterChip(selected = true, onClick = { expanded = true },
                    leadingIcon = { Glyph(R.drawable.line_phone) },
                    label = { Text(device?.name ?: stringResource(R.string.choose)) },
                    trailingIcon = { Glyph(R.drawable.line_next) })
                DropdownMenu(expanded, { expanded = false }) {
                    devices.orEmpty().forEach { item ->
                        DropdownMenuItem(text = { Text(item.name + " · " + item.phone.takeLast(4)) },
                            onClick = { selected = item.entity.id; expanded = false })
                    }
                }
            }
            if (device != null) {
                ChoiceRow(R.string.console_authentication_title, icon = R.drawable.line_shield) {
                    authenticate(device)
                }
                LazyColumn(verticalArrangement = Arrangement.spacedBy(Space.row),
                    contentPadding = PaddingValues(bottom = Space.page)) {
                    groups.forEach { (heading, commands) ->
                        item { HeadingText(heading) }
                        item {
                            Panel {
                                commands.forEachIndexed { index, command ->
                                    if (index > 0) HorizontalDivider()
                                    val keyword = command.entity.command
                                    Row(Modifier.fillMaxWidth().clickable { onCommand(selected, command) }
                                        .padding(vertical = Space.small),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(Space.row)) {
                                        Glyph(commandIcon(keyword))
                                        Column(Modifier.weight(1f)) {
                                            Text(stringResource(command.name), fontWeight = FontWeight.SemiBold)
                                            Hint(keyword)
                                        }
                                        if (command.isAuth) Glyph(R.drawable.line_shield, R.string.console_authentication_title, Modifier.size(18.dp))
                                        Glyph(R.drawable.line_next)
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (devices == null) CircularProgressIndicator()
            else Hint(stringResource(R.string.unavailable))
        }
    }
}

@ScreenPreview
@Composable
private fun PreviewCommands() {
    AppTheme {
        CommandsContent(1, PreviewSamples.devices, PreviewSamples.commands.commands.map(::Command), {}, { _, _ -> }, {})
    }
}
