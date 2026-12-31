package diy.apps.smshelper.compose.console

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.preview.PreviewSamples
import diy.apps.smshelper.ui.preview.ScreenPreview
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.compose.commands.commandIcon
import diy.apps.smshelper.domain.CommandDetail
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.ui.widget.*

@Composable
fun ConsoleScreen(
    deviceId: Int,
    commandId: String,
    onBack: () -> Unit,
    viewModel: ConsoleViewModel = hiltViewModel<ConsoleViewModel, ConsoleViewModel.Factory>(
        creationCallback = { it.create(deviceId, commandId) }
    )
) {
    val result by viewModel.result.collectAsState()
    val command = viewModel.command
    val current = result?.device
    if (command == null || current == null) {
        Page(R.string.console_title, onBack) { modifier ->
            Box(modifier, contentAlignment = Alignment.Center) {
                if (command != null && result == null) CircularProgressIndicator()
                else Hint(stringResource(R.string.unavailable))
            }
        }
        return
    }
    val context = LocalContext.current
    key(commandId, deviceId) {
        ConsoleContent(current, command, onBack,
            openDraft = { context.openDraft(current, it) },
            authenticate = { context.openAuthentication(current) })
    }
}

@Composable
private fun ConsoleContent(
    device: RemoteDevice, command: CommandDetail, onBack: () -> Unit,
    openDraft: (String) -> Boolean, authenticate: () -> Unit,
    initialValues: Array<String?> = arrayOfNulls(command.params.size),
    initiallyOpened: Boolean = false
) {
    val clipboard = LocalClipboardManager.current
    val keyword = command.entity.command
    var values by rememberSaveable { mutableStateOf(initialValues) }
    var active by rememberSaveable { mutableIntStateOf(-1) }
    var mmol by rememberSaveable { mutableStateOf(true) }
    var recordedDay by rememberSaveable { mutableStateOf("") }
    var opened by remember(device.entity) { mutableStateOf(initiallyOpened) }
    var invalidTime by remember { mutableStateOf(false) }
    val complete = values.all { it != null }
    val body = (listOf(keyword) + values.filterNotNull().filter { it.isNotBlank() }).joinToString(" ")
    val carbTime = if (keyword == "CARBS") values.firstOrNull()?.substringAfter(' ', "") else null

    fun checkTime(): Boolean {
        invalidTime = !carbTime.isNullOrBlank() && !validCarbTime(carbTime, recordedDay)
        if (invalidTime) opened = false
        return !invalidTime
    }

    Page(R.string.console_title, onBack, bottom = {
        Action(R.string.console_send_command, complete, R.drawable.line_sms, outline = true) {
            if (checkTime()) opened = openDraft(body)
        }
        if (command.isAuth) {
            Action(R.string.console_send_authentication, opened, R.drawable.line_shield) {
                if (checkTime()) authenticate()
            }
        }
        Hint(stringResource(when {
            invalidTime -> R.string.time_invalid
            !command.isAuth -> R.string.sms_confirm
            opened -> R.string.sms_wait
            else -> R.string.sms_first
        }), invalidTime)
    }) { modifier ->
        Column(modifier.verticalScroll(rememberScrollState()).padding(vertical = Space.row),
            verticalArrangement = Arrangement.spacedBy(Space.page)) {
            Row(verticalAlignment = Alignment.CenterVertically) { DeviceName(device) }
            Panel {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Space.row)) {
                    Glyph(commandIcon(keyword))
                    Column {
                        Text(stringResource(command.name), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Hint(keyword)
                    }
                }
                Hint(stringResource(command.description))
                command.params.forEachIndexed { index, param ->
                    ChoiceRow(param.title(keyword), param.display(values[index], mmol)) { active = index }
                }
            }
            HeadingText(R.string.sms_preview)
            Panel {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (complete) {
                        Text(body, Modifier.weight(1f), fontFamily = FontFamily.Monospace)
                        IconButton(onClick = { if (checkTime()) clipboard.setText(AnnotatedString(body)) }) {
                            Glyph(R.drawable.line_copy, R.string.copy)
                        }
                    } else Hint(stringResource(R.string.sms_incomplete))
                }
            }
        }
    }
    command.params.getOrNull(active)?.let { param ->
        val index = active
        ParameterSheet(param, keyword, values[index], mmol, recordedDay, { active = -1 }) { value, unit, day ->
            if (value != values[index] || unit != mmol || day != recordedDay) opened = false
            values = values.copyOf().also { it[index] = value }
            mmol = unit
            recordedDay = day
            invalidTime = false
            active = -1
        }
    }
}

@Composable
private fun SampleConsole(auth: Boolean, opened: Boolean) {
    val repository = PreviewSamples.commands
    val command = CommandDetail(if (auth) repository.commandLoopSuspend else repository.commandBg)
    AppTheme {
        ConsoleContent(PreviewSamples.devices.first(), command, {}, { true }, {},
            initialValues = if (auth) arrayOf("30") else emptyArray(), initiallyOpened = opened)
    }
}

@ScreenPreview
@Composable
private fun PreviewBeforeCommand() = SampleConsole(auth = true, opened = false)

@ScreenPreview
@Composable
private fun PreviewAfterCommand() = SampleConsole(auth = true, opened = true)

@ScreenPreview
@Composable
private fun PreviewWithoutAuth() = SampleConsole(auth = false, opened = false)
