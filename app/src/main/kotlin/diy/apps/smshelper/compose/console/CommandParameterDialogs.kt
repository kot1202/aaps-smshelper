package diy.apps.smshelper.compose.console

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.preview.ComponentPreview
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.repositories.entites.CommandParam
import diy.apps.smshelper.ui.widget.*
import java.math.RoundingMode
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ParameterSheet(
    param: CommandParam, keyword: String, initial: String?, initialMmol: Boolean,
    initialDay: String, dismiss: () -> Unit, apply: (String, Boolean, String) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = dismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = colors.surfaceContainerLowest
    ) {
        ParameterContent(param, keyword, initial, initialMmol, initialDay, dismiss, apply)
    }
}

@Composable
private fun ParameterContent(
    param: CommandParam, keyword: String, initial: String?, initialMmol: Boolean,
    initialDay: String, dismiss: () -> Unit, apply: (String, Boolean, String) -> Unit
) {
    val parts = initial.orEmpty().split(' ')
    val title = param.title(keyword)
    var primary by rememberSaveable {
        mutableStateOf(parts.first().removeSuffix("%").ifEmpty {
            if (param == CommandParam.Minute) durationSpecs[keyword]?.initial?.toString().orEmpty() else ""
        })
    }
    var extra by rememberSaveable { mutableStateOf(parts.getOrNull(1).orEmpty()) }
    var include by rememberSaveable { mutableStateOf(extra.isNotEmpty()) }
    var percent by rememberSaveable { mutableStateOf(parts.first().endsWith('%')) }
    var mmol by rememberSaveable { mutableStateOf(initialMmol) }
    var day by rememberSaveable { mutableStateOf(initialDay) }
    val bgScale = if (mmol) PickerScales.mmol else PickerScales.mg
    val rateScale = if (percent) PickerScales.basalPercent else PickerScales.basalRate
    val amountScale = PickerScales.bolus
    val carbScale = PickerScales.carbs
    val profileScale = PickerScales.profilePercent
    val valid = when (param) {
        CommandParam.Bg -> bgScale.index(primary) != null
        CommandParam.Minute -> durationSpecs.getValue(keyword).scale.index(primary) != null
        CommandParam.TempBasal -> rateScale.index(primary) != null &&
            (!include || durationSpecs.getValue(keyword).scale.index(extra) != null)
        CommandParam.Bolus, CommandParam.BolusAmount -> amountScale.index(primary) != null
        CommandParam.Carbs -> carbScale.index(primary) != null && (!include || validCarbTime(extra, day))
        CommandParam.Profile -> primary.matches(Regex("[0-9]+")) && (primary.toIntOrNull() ?: 0) > 0 &&
            (!include || profileScale.index(extra) != null)
        CommandParam.Target -> primary in targets
        CommandParam.HelpFunction -> primary in helpTopics
    }

    fun confirm() {
        if (!valid) return
        if (param == CommandParam.Carbs && include && !validCarbTime(extra, day)) {
            extra = ""
            return
        }
        val first = when (param) {
            CommandParam.Bg -> bgScale.at(bgScale.index(primary) ?: return)
            CommandParam.TempBasal -> primary.normalized() + if (percent) "%" else ""
            CommandParam.Bolus, CommandParam.BolusAmount -> primary.normalized()
            CommandParam.Profile -> primary.toInt().toString()
            else -> primary
        }
        val second = when {
            !include -> ""
            param == CommandParam.Bolus -> "MEAL"
            param == CommandParam.BolusAmount -> ""
            else -> extra
        }
        apply(listOf(first, second).filter(String::isNotEmpty).joinToString(" "), mmol,
            if (param == CommandParam.Carbs && include) day else "")
    }

    // Let short sheets wrap their content. Only the parameter area scrolls on small displays.
    Column(
        Modifier.fillMaxWidth().wrapContentHeight().imePadding()
            .padding(start = Space.page, end = Space.page, bottom = Space.small),
        verticalArrangement = Arrangement.spacedBy(Space.small)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(title), Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold)
            IconButton(onClick = dismiss) { Glyph(R.drawable.line_close, R.string.close, tint = colors.onSurfaceVariant) }
        }
        Column(Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(Space.small)) {
            when (param) {
                CommandParam.Bg -> {
                    Modes(R.string.unit_mmol, R.string.unit_mg, mmol) { useMmol ->
                        if (useMmol != mmol) {
                            val value = primary.toBigDecimalOrNull()
                            primary = when {
                                value == null -> ""
                                useMmol -> value.divide(18.toBigDecimal(), 1, RoundingMode.HALF_UP).toPlainString()
                                else -> (value * 18.toBigDecimal()).setScale(0, RoundingMode.HALF_UP).toPlainString()
                            }
                            mmol = useMmol
                        }
                    }
                    NumberPicker(title, primary, bgScale,
                        stringResource(if (mmol) R.string.unit_mmol else R.string.unit_mg)) { primary = it }
                }
                CommandParam.Minute -> {
                    NumberPicker(title, primary, durationSpecs.getValue(keyword).scale, stringResource(R.string.unit_minute)) { primary = it }
                }
                CommandParam.TempBasal -> {
                    Modes(R.string.temp_basal_absolute, R.string.temp_basal_percent, !percent) { absolute ->
                        if (absolute == percent) {
                            percent = !absolute
                            primary = ""
                        }
                    }
                    Hint(stringResource(R.string.pump_hint))
                    NumberPicker(title, primary, rateScale,
                        stringResource(if (percent) R.string.unit_pct else R.string.unit_rate)) { primary = it }
                    Toggle(R.string.custom_duration, include) { include = it }
                    if (include) NumberPicker(R.string.duration, extra, durationSpecs.getValue(keyword).scale,
                        stringResource(R.string.unit_minute), compact = true) { extra = it }
                }
                CommandParam.Bolus, CommandParam.BolusAmount -> {
                    NumberPicker(title, primary, amountScale, stringResource(R.string.unit_u)) { primary = it }
                    if (param == CommandParam.Bolus) {
                        Toggle(R.string.meal_label, include, R.string.meal_hint) { include = it }
                    }
                }
                CommandParam.Carbs -> {
                    NumberPicker(title, primary, carbScale, stringResource(R.string.unit_grams)) { primary = it }
                    Toggle(R.string.custom_time, include) {
                        include = it
                        if (it && !validCarbTime(extra, day)) {
                            day = clockText("yyyyMMdd")
                            extra = clockText("HH:mm")
                        }
                    }
                    if (include) CarbTime(extra, day) { time, date ->
                        extra = time
                        day = date
                    }
                }
                CommandParam.Profile -> {
                    OutlinedTextField(primary, { primary = it }, Modifier.fillMaxWidth(),
                        label = { Text(stringResource(R.string.profile_index)) }, singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = primary.isNotEmpty() && (!primary.all { it in '0'..'9' } || (primary.toIntOrNull() ?: 0) <= 0))
                    Hint(stringResource(R.string.profile_hint))
                    Toggle(R.string.custom_percent, include) {
                        include = it
                        if (it && extra.isBlank()) extra = "100"
                    }
                    if (include) NumberPicker(R.string.custom_percent, extra, profileScale,
                        stringResource(R.string.unit_pct)) { extra = it }
                }
                CommandParam.Target -> Targets(primary) { primary = it }
                CommandParam.HelpFunction -> HelpGroups(primary) { primary = it }
            }
        }
        Action(R.string.action_confirm, valid) { confirm() }
    }
}

private fun String.normalized() = toBigDecimal().stripTrailingZeros().toPlainString()

@Composable
private fun Modes(first: Int, second: Int, selected: Boolean, choose: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().background(colors.surfaceContainer, MaterialTheme.shapes.medium)) {
        listOf(first, second).forEach { option ->
            val active = (first == option) == selected
            Surface(onClick = { choose(first == option) }, modifier = Modifier.weight(1f),
                shape = MaterialTheme.shapes.medium, color = if (active) colors.primaryContainer else colors.surfaceContainer) {
                Text(stringResource(option), Modifier.padding(Space.page), textAlign = TextAlign.Center,
                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun Toggle(title: Int, checked: Boolean, subtitle: Int? = null, change: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().background(colors.surfaceContainer, MaterialTheme.shapes.medium)
        .toggleable(checked, role = Role.Switch, onValueChange = change).padding(Space.row),
        verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(stringResource(title), fontWeight = FontWeight.SemiBold)
            if (subtitle != null) Hint(stringResource(subtitle))
        }
        Switch(checked, onCheckedChange = null)
    }
}

@Composable
private fun Targets(selected: String, change: (String) -> Unit) {
    targets.forEach { (code, name) ->
        val icon = when (code) {
            "MEAL" -> R.drawable.line_meal
            "ACTIVITY" -> R.drawable.line_run
            else -> R.drawable.line_drop
        }
        Surface(onClick = { change(code) }, shape = MaterialTheme.shapes.medium,
            color = if (selected == code) colors.primaryContainer else colors.surfaceContainer) {
            Row(Modifier.fillMaxWidth().padding(Space.page), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Space.row)) {
                Glyph(icon)
                Column(Modifier.weight(1f)) {
                    Text(stringResource(name), fontWeight = FontWeight.Bold)
                    Hint(code)
                }
                RadioButton(selected == code, null)
            }
        }
    }
}

@Composable
private fun HelpGroups(selected: String, change: (String) -> Unit) {
    val topics = helpTopics.entries.toList()
    @Composable
    fun Cell(entry: Map.Entry<String, Int>, modifier: Modifier) {
        val active = selected == entry.key
        Surface(onClick = { change(entry.key) }, modifier = modifier, shape = MaterialTheme.shapes.medium,
            color = if (active) colors.primaryContainer else colors.surfaceContainer) {
            Text(stringResource(entry.value), Modifier.padding(horizontal = 4.dp, vertical = Space.page),
                textAlign = TextAlign.Center, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal)
        }
    }
    Cell(topics.first(), Modifier.fillMaxWidth())
    topics.drop(1).chunked(3).forEach { row ->
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Space.small)) {
            row.forEach { Cell(it, Modifier.weight(1f)) }
            repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
        }
    }
}

@Composable
private fun CarbTime(time: String, day: String, change: (String, String) -> Unit) {
    val now by produceState(Date()) {
        while (true) {
            value = Date()
            delay(60_000L - System.currentTimeMillis() % 60_000L)
        }
    }
    val today = clockText("yyyyMMdd", now)
    val maxHour = clockText("HH", now).toInt()
    val maxMinute = clockText("mm", now).toInt()
    val hour = time.substringBefore(':').toIntOrNull() ?: 0
    val minute = time.substringAfter(':').toIntOrNull() ?: 0
    fun set(h: Int, m: Int) = change(String.format(Locale.US, "%02d:%02d", h, m), today)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically) {
        TimePart(hour, maxHour) { set(it, if (it == maxHour) minOf(minute, maxMinute) else minute) }
        Text(" : ", style = MaterialTheme.typography.titleLarge)
        TimePart(minute, if (hour == maxHour) maxMinute else 59) { set(hour, it) }
    }
    Hint(stringResource(if (validCarbTime(time, day)) R.string.time_limit else R.string.time_invalid))
}

@Composable
private fun TimePart(current: Int, max: Int, select: (Int) -> Unit) {
    var open by remember { mutableStateOf(false) }
    Box {
        FilledTonalButton(onClick = { open = true }, shape = MaterialTheme.shapes.medium) {
            Text(current.toString().padStart(2, '0'), style = MaterialTheme.typography.titleLarge)
        }
        DropdownMenu(open, { open = false }, modifier = Modifier.heightIn(max = 240.dp)) {
            for (value in 0..max) {
                DropdownMenuItem(text = { Text(value.toString().padStart(2, '0')) },
                    onClick = { open = false; select(value) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SampleParameter(param: CommandParam, keyword: String, value: String) {
    AppTheme {
        Surface(color = colors.surfaceContainerLowest, shape = MaterialTheme.shapes.extraLarge) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                BottomSheetDefaults.DragHandle()
                ParameterContent(param, keyword, value, true, clockText("yyyyMMdd"), {}) { _, _, _ -> }
            }
        }
    }
}

@ComponentPreview
@Composable
private fun PreviewGlucose() = SampleParameter(CommandParam.Bg, "CAL", "5.6")

@ComponentPreview
@Composable
private fun PreviewMinutes() = SampleParameter(CommandParam.Minute, "LOOP SUSPEND", "30")

@ComponentPreview
@Composable
private fun PreviewBasal() = SampleParameter(CommandParam.TempBasal, "BASAL", "80%")

@ComponentPreview
@Composable
private fun PreviewBasalDuration() = SampleParameter(CommandParam.TempBasal, "BASAL", "0.3 30")

@ComponentPreview
@Composable
private fun PreviewBolus() = SampleParameter(CommandParam.Bolus, "BOLUS", "1.2")

@ComponentPreview
@Composable
private fun PreviewExtendedAmount() = SampleParameter(CommandParam.BolusAmount, "EXTENDED", "1.2")

@ComponentPreview
@Composable
private fun PreviewCarbs() = SampleParameter(CommandParam.Carbs, "CARBS", "30 00:00")

@ComponentPreview
@Composable
private fun PreviewProfile() = SampleParameter(CommandParam.Profile, "PROFILE", "2 100")

@ComponentPreview
@Composable
private fun PreviewTarget() = SampleParameter(CommandParam.Target, "TARGET", "MEAL")

@ComponentPreview
@Composable
private fun PreviewHelp() = SampleParameter(CommandParam.HelpFunction, "HELP", "")
