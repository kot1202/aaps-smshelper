package diy.apps.smshelper.compose.console

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import diy.apps.smshelper.R
import diy.apps.smshelper.repositories.entites.CommandParam
import diy.apps.smshelper.ui.widget.Scale
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

internal val targets = linkedMapOf(
    "MEAL" to R.string.target_meal,
    "ACTIVITY" to R.string.target_activity,
    "HYPO" to R.string.target_hypo
)

internal val helpTopics = linkedMapOf(
    "" to R.string.all_commands,
    "BG" to R.string.help_bg, "LOOP" to R.string.help_loop, "PUMP" to R.string.help_pump,
    "BASAL" to R.string.help_basal, "BOLUS" to R.string.help_bolus, "EXTENDED" to R.string.help_extended,
    "CAL" to R.string.help_cal, "PROFILE" to R.string.help_profile, "TARGET" to R.string.help_target,
    "SMS" to R.string.help_sms, "CARBS" to R.string.help_carbs, "HELP" to R.string.help_help,
    "RESTART" to R.string.help_restart, "AAPSCLIENT" to R.string.help_client
)

// Ranges are input controls, not pump capabilities. The receiving AAPS validates the active pump.
internal object PickerScales {
    val mmol = Scale(20, 300, decimals = 1)
    val mg = Scale(36, 540)
    val basalPercent = Scale(0, 1000)
    val basalRate = Scale(0, 99999, decimals = 3)
    val bolus = Scale(1, 5000, decimals = 2, showRange = true)
    val carbs = Scale(1, 999)
    val profilePercent = Scale(30, 250)
}

internal data class DurationSpec(val title: Int, val scale: Scale, val initial: Int? = null)

internal val durationSpecs = mapOf(
    "LOOP SUSPEND" to DurationSpec(R.string.pause_time,
        Scale(1, 180, presets = listOf(15, 30, 45, 60), showRange = true)),
    "PUMP DISCONNECT" to DurationSpec(R.string.disconnect_time,
        Scale(1, 120, presets = listOf(15, 30, 60, 120), showRange = true)),
    "EXTENDED" to DurationSpec(R.string.duration,
        Scale(1, 1440, presets = listOf(30, 60, 90, 120), showRange = true)),
    "BASAL" to DurationSpec(R.string.duration,
        Scale(1, 1440, presets = listOf(15, 30, 60, 120), showRange = true))
)

internal fun CommandParam.title(keyword: String) = when (this) {
    CommandParam.Bg -> R.string.bg_title
    CommandParam.Minute -> durationSpecs.getValue(keyword).title
    CommandParam.TempBasal -> R.string.help_basal
    CommandParam.Bolus, CommandParam.BolusAmount -> R.string.bolus_amount
    CommandParam.Carbs -> R.string.help_carbs
    CommandParam.Profile -> R.string.profile_picker_title
    CommandParam.Target -> R.string.group_target
    CommandParam.HelpFunction -> R.string.help_function_picker_title
}

@Composable
internal fun CommandParam.display(value: String?, mmol: Boolean): String {
    if (value == null) return stringResource(R.string.choose)
    val first = value.substringBefore(' ')
    val extra = value.substringAfter(' ', "")
    fun withExtra(unit: String, suffix: String = extra) =
        listOf(first, unit, suffix).filter { it.isNotEmpty() }.joinToString(" ")
    return when (this) {
        CommandParam.Bg -> withExtra(stringResource(if (mmol) R.string.unit_mmol else R.string.unit_mg))
        CommandParam.Minute -> withExtra(stringResource(R.string.unit_minute))
        CommandParam.TempBasal -> withExtra(if (first.endsWith("%")) "" else stringResource(R.string.unit_rate),
            if (extra.isBlank()) "" else extra + " " + stringResource(R.string.unit_minute))
        CommandParam.Bolus, CommandParam.BolusAmount -> withExtra(stringResource(R.string.unit_u),
            if (extra.isBlank()) "" else stringResource(R.string.target_meal))
        CommandParam.Carbs -> withExtra(stringResource(R.string.unit_grams))
        CommandParam.Profile -> withExtra("", if (extra.isBlank()) "" else "$extra%")
        CommandParam.Target -> stringResource(targets.getValue(first))
        CommandParam.HelpFunction -> stringResource(helpTopics.getValue(first))
    }
}

internal fun clockText(pattern: String, instant: Date = Date()): String =
    SimpleDateFormat(pattern, Locale.US).format(instant)

// SMS carries a local time only. Never silently reuse yesterday's selection after midnight.
internal fun validCarbTime(time: String, day: String): Boolean {
    val now = Date()
    return day == clockText("yyyyMMdd", now) &&
        time.matches(Regex("([01][0-9]|2[0-3]):[0-5][0-9]")) && time <= clockText("HH:mm", now)
}
