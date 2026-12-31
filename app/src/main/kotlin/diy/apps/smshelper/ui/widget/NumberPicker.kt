package diy.apps.smshelper.ui.widget

import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.preview.ComponentPreview
import diy.apps.smshelper.ui.theme.AppTheme
import java.math.BigDecimal
import kotlinx.coroutines.delay

/** Integer ticks keep decimal steps exact, including the value used in SMS. */
data class Scale(
    val min: Int, val max: Int, val step: Int = 1, val decimals: Int = 0,
    val presets: List<Int> = emptyList(), val showRange: Boolean = false
) {
    init {
        require(min >= 0 && max >= min && step > 0 && (max - min) % step == 0)
        require(presets.all { it in min..max && (it - min) % step == 0 })
    }

    val count get() = (max - min) / step + 1
    fun format(tick: Int): String {
        val value = BigDecimal.valueOf(tick.toLong(), decimals)
        return if (decimals > 1) value.stripTrailingZeros().toPlainString() else value.toPlainString()
    }
    fun index(text: String): Int? {
        if (!text.matches(Regex("[0-9]+([.,][0-9]+)?"))) return null
        val tick = runCatching {
            text.replace(',', '.').toBigDecimal().movePointRight(decimals).intValueExact()
        }.getOrNull() ?: return null
        return if (tick in min..max && (tick - min) % step == 0) (tick - min) / step else null
    }

    fun at(index: Int) = format(min + index * step)
}

@Composable
fun NumberPicker(label: Int, value: String, scale: Scale, unit: String, compact: Boolean = false, change: (String) -> Unit) {
    val index = scale.index(value)
    var editing by rememberSaveable { mutableStateOf(false) }
    if (!compact && scale.showRange) {
        Hint(stringResource(R.string.adjust_range, scale.format(scale.min), scale.format(scale.max), unit, scale.format(scale.step)))
    }
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        StepButton(false, index != null && index > 0) { if (index != null) change(scale.at(index - 1)) }
        Row(
            Modifier.weight(1f).clickable { editing = true }.heightIn(min = Space.touch),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(value.ifEmpty { "—" }, Modifier.alignByBaseline(),
                style = if (compact) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.displaySmall,
                color = colors.primary, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(Space.small))
            Text(unit, Modifier.alignByBaseline(), color = colors.primary, style = MaterialTheme.typography.titleMedium)
        }
        StepButton(true, index == null || index < scale.count - 1) { change(scale.at(if (index == null && scale.min == 0) 1 else (index ?: -1) + 1)) }
    }
    if (!compact) {
        Text(stringResource(R.string.tap_value), Modifier.fillMaxWidth().clickable { editing = true },
            textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
        key(scale) { TickStrip(scale, index) { change(scale.at(it)) } }
    }
    if (scale.presets.isNotEmpty()) {
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(Space.small)) {
            scale.presets.forEach { tick ->
                val preset = scale.format(tick)
                FilterChip(selected = value == preset, onClick = { change(preset) }, label = { Text("$preset $unit") })
            }
        }
    }
    if (editing) {
        var input by rememberSaveable { mutableStateOf(value) }
        val valid = scale.index(input)
        AlertDialog(onDismissRequest = { editing = false },
            title = { Text(stringResource(label)) },
            text = {
                Column {
                    OutlinedTextField(input, { input = it }, singleLine = true,
                        suffix = { Text(unit) }, isError = valid == null,
                        keyboardOptions = KeyboardOptions(keyboardType = if (scale.decimals == 0) KeyboardType.Number else KeyboardType.Decimal))
                    if (valid == null) Hint(stringResource(R.string.invalid_value), true)
                    Hint(stringResource(R.string.adjust_range, scale.format(scale.min), scale.format(scale.max), unit, scale.format(scale.step)))
                }
            },
            confirmButton = {
                TextButton(enabled = valid != null, onClick = {
                    valid?.let { change(scale.at(it)) }
                    editing = false
                }) { Text(stringResource(R.string.action_confirm)) }
            },
            dismissButton = { TextButton(onClick = { editing = false }) { Text(stringResource(R.string.action_cancel)) } }
        )
    }
}

@Composable
private fun StepButton(plus: Boolean, enabled: Boolean, click: () -> Unit) {
    val increase = stringResource(R.string.increase)
    val decrease = stringResource(R.string.decrease)
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val currentClick by rememberUpdatedState(click)
    var repeated by remember { mutableStateOf(false) }
    LaunchedEffect(pressed, enabled) {
        if (pressed && enabled) {
            repeated = false
            delay(450)
            while (true) {
                repeated = true
                currentClick()
                delay(110)
            }
        }
    }
    FilledTonalIconButton(onClick = { if (!repeated) click() else repeated = false },
        enabled = enabled, interactionSource = source, modifier = Modifier.size(Space.touch)) {
        Text(if (plus) "+" else "−", style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { contentDescription = if (plus) increase else decrease })
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TickStrip(scale: Scale, index: Int?, select: (Int) -> Unit) {
    val state = rememberLazyListState(initialFirstVisibleItemIndex = index ?: 0)
    val haptics = LocalHapticFeedback.current
    val currentSelect by rememberUpdatedState(select)
    val selected by rememberUpdatedState(index)
    val cell = Space.rulerCell
    val px = with(LocalDensity.current) { cell.roundToPx() }
    val nearest by remember(state, px) {
        derivedStateOf {
            (state.firstVisibleItemIndex + if (state.firstVisibleItemScrollOffset * 2 >= px) 1 else 0)
                .coerceIn(0, scale.count - 1)
        }
    }
    LaunchedEffect(index, state.isScrollInProgress) {
        if (!state.isScrollInProgress && index != null && nearest != index) state.scrollToItem(index)
    }
    LaunchedEffect(state, px) {
        snapshotFlow { state.isScrollInProgress to nearest }.collect { (moving, target) ->
            if (moving && target != selected) {
                haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                currentSelect(target)
            }
        }
    }
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val visibleCells = ((maxWidth / cell).toInt().coerceAtLeast(1) - 1) / 2 * 2 + 1
        val stripWidth = (cell * visibleCells).coerceAtMost(maxWidth)
        LazyRow(state = state, modifier = Modifier.width(stripWidth).align(Alignment.Center),
            contentPadding = PaddingValues(horizontal = ((stripWidth - cell) / 2).coerceAtLeast(0.dp)),
            flingBehavior = rememberSnapFlingBehavior(lazyListState = state)) {
            items(scale.count) { tick ->
                val active = index == tick
                Column(Modifier.width(cell).clickable { select(tick) }.padding(vertical = Space.small),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.width(if (active) 3.dp else 2.dp).height(26.dp)
                        .background(if (active) colors.primary else colors.outlineVariant))
                    Text(scale.at(tick), style = MaterialTheme.typography.labelMedium,
                        color = if (active) colors.primary else colors.onSurfaceVariant)
                }
            }
        }
    }
}

@ComponentPreview
@Composable
private fun PreviewNumberPicker() {
    AppTheme {
        Surface {
            Column(Modifier.padding(Space.page), verticalArrangement = Arrangement.spacedBy(Space.row)) {
                NumberPicker(R.string.duration, "30", Scale(5, 120, 5, presets = listOf(15, 30, 45, 60)),
                    stringResource(R.string.unit_minute)) {}
            }
        }
    }
}
