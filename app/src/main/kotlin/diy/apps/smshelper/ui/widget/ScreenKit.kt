package diy.apps.smshelper.ui.widget

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.preview.ComponentPreview
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.ui.preview.PreviewSamples
import diy.apps.smshelper.domain.RemoteDevice

object Space {
    val small = 8.dp
    val row = 12.dp
    val page = 16.dp
    val action = 54.dp
    val touch = 48.dp
    val counter = 52.dp
    val emptyArt = 136.dp
    val rulerCell = 64.dp
}

val colors: ColorScheme
    @Composable get() = MaterialTheme.colorScheme

@Composable
fun Glyph(id: Int, label: Int? = null, modifier: Modifier = Modifier.size(24.dp), tint: Color = colors.primary) {
    Icon(painterResource(id), label?.let { stringResource(it) }, modifier, tint)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Page(
    title: Int,
    back: (() -> Unit)? = null,
    bottom: @Composable ColumnScope.() -> Unit = {},
    content: @Composable (Modifier) -> Unit,
) {
    Scaffold(
        modifier = Modifier.imePadding(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(title), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (back != null) IconButton(onClick = back) {
                        Glyph(R.drawable.ic_back, R.string.back, tint = colors.onSurface)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colors.background)
            )
        },
        bottomBar = {
            Column(
                Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = Space.page, vertical = Space.small),
                verticalArrangement = Arrangement.spacedBy(Space.small),
                horizontalAlignment = Alignment.CenterHorizontally,
                content = bottom
            )
        }
    ) { insets ->
        content(Modifier.fillMaxSize().padding(insets).consumeWindowInsets(insets).padding(horizontal = Space.page))
    }
}

@Composable
fun Action(label: Int, enabled: Boolean = true, icon: Int? = null, outline: Boolean = false, click: () -> Unit) {
    val shape = MaterialTheme.shapes.large
    val modifier = Modifier.fillMaxWidth().heightIn(min = Space.action)
    val body: @Composable RowScope.() -> Unit = {
        if (icon != null) {
            Glyph(icon, tint = LocalContentColor.current)
            Spacer(Modifier.width(Space.small))
        }
        Text(stringResource(label), style = MaterialTheme.typography.titleMedium)
    }
    if (outline) {
        OutlinedButton(onClick = click, modifier = modifier, enabled = enabled, shape = shape,
            border = BorderStroke(1.dp, if (enabled) colors.primary else colors.outlineVariant),
            colors = ButtonDefaults.outlinedButtonColors(containerColor = colors.surfaceContainerLowest), content = body)
    } else Button(onClick = click, modifier = modifier, enabled = enabled, shape = shape, content = body)
}

@Composable
fun Panel(content: @Composable ColumnScope.() -> Unit) {
    Surface(Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.large,
        color = colors.surfaceContainerLowest, shadowElevation = 1.dp) {
        Column(Modifier.padding(Space.row), verticalArrangement = Arrangement.spacedBy(Space.small), content = content)
    }
}

@Composable
fun HeadingText(id: Int) {
    Text(stringResource(id), Modifier.padding(top = Space.small), style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold)
}

@Composable
fun Hint(text: String, error: Boolean = false) {
    Text(text, color = if (error) colors.error else colors.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
}

@Composable
fun ChoiceRow(label: Int, value: String = "", icon: Int? = null, click: () -> Unit) {
    Surface(onClick = click, color = colors.primaryContainer, shape = MaterialTheme.shapes.medium) {
        Row(Modifier.fillMaxWidth().heightIn(min = Space.counter).padding(Space.row),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Space.small)) {
            if (icon != null) Glyph(icon)
            Text(stringResource(label), Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
            if (value.isNotBlank()) Text(value, Modifier.weight(1f, fill = false), textAlign = TextAlign.End, color = colors.onPrimaryContainer, fontWeight = FontWeight.Bold)
            Glyph(R.drawable.line_next)
        }
    }
}

@Composable
fun RowScope.DeviceName(device: RemoteDevice) {
    Glyph(R.drawable.line_phone, modifier = Modifier.size(32.dp))
    Column(Modifier.weight(1f).padding(horizontal = Space.small)) {
        Text(device.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Hint(device.phone.replaceRange(0, (device.phone.length - 4).coerceAtLeast(0), "•••• "))
    }
}

@ComponentPreview
@Composable
private fun PreviewSharedControls() {
    AppTheme {
        Surface(color = colors.background) {
            Column(Modifier.padding(Space.page), verticalArrangement = Arrangement.spacedBy(Space.row)) {
                Panel {
                    Row(verticalAlignment = Alignment.CenterVertically) { DeviceName(PreviewSamples.devices.first()) }
                    ChoiceRow(R.string.choose_command) {}
                }
                Action(R.string.console_send_command, icon = R.drawable.line_sms, outline = true) {}
                Action(R.string.console_send_authentication, false, R.drawable.line_shield) {}
                Action(R.string.console_send_authentication, true, R.drawable.line_shield) {}
            }
        }
    }
}
