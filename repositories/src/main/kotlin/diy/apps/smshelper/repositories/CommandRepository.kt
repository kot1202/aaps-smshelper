package diy.apps.smshelper.repositories

import diy.apps.smshelper.repositories.entites.CommandEntity
import diy.apps.smshelper.repositories.entites.CommandParam
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CommandRepository @Inject constructor() {

    // ============================== CGM 数据 ==============================

    val commandBg = CommandEntity(
        id = "Bg",
        name = R.string.cmd_bg_name,
        description = R.string.cmd_bg_desc,
        command = "BG",
        summary = "Returns the last BG, delta, IOB (bolus and basal), and COB.",
        authentication = false,
    )

    val commandCal = CommandEntity(
        id = "Cal",
        name = R.string.cmd_cal_name,
        description = R.string.cmd_cal_desc,
        command = "CAL",
        summary = "CAL 5.6/90. Use the value appropriate to the configured glucose unit.",
        authentication = true,
        params = listOf(CommandParam.Bg),
    )

    // ============================== 胰岛素泵 ==============================

    val commandPump = CommandEntity(
        id = "Pump",
        name = R.string.cmd_pump_name,
        description = R.string.cmd_pump_desc,
        command = "PUMP",
        summary = "Returns the last connection, temporary basal, IOB, reservoir, and battery status.",
        authentication = false,
    )

    val commandPumpDisconnect = CommandEntity(
        id = "PumpDisconnect",
        name = R.string.cmd_pumpdisconnect_name,
        description = R.string.cmd_pumpdisconnect_desc,
        command = "PUMP DISCONNECT",
        summary = "PUMP DISCONNECT 30 disconnects the pump for 30 minutes.",
        authentication = true,
        params = listOf(CommandParam.Minute),
    )

    val commandPumpConnect = CommandEntity(
        id = "PumpConnect",
        name = R.string.cmd_pumpconnect_name,
        description = R.string.cmd_pumpconnect_desc,
        command = "PUMP CONNECT",
        summary = "Reconnects the pump.",
        authentication = true,
    )

    // ============================== 临时基础率 ==============================

    val commandTempBasal = CommandEntity(
        id = "TempBasal",
        name = R.string.cmd_tempbasal_name,
        description = R.string.cmd_tempbasal_desc,
        command = "BASAL",
        summary = "Supports BASAL 0.3, BASAL 0.3 20, BASAL 30%, and BASAL 30% 50.",
        authentication = true,
        params = listOf(CommandParam.TempBasal),
    )

    val commandTempBasalStop = CommandEntity(
        id = "TempBasalStop",
        name = R.string.cmd_tempbasalstop_name,
        description = R.string.cmd_tempbasalstop_desc,
        command = "BASAL STOP",
        summary = "BASAL STOP. BASAL CANCEL is an equivalent alias.",
        authentication = true,
    )

    // ============================== 闭环 ==============================

    val commandLoopStatus = CommandEntity(
        id = "LoopStatus",
        name = R.string.cmd_loopstatus_name,
        description = R.string.cmd_loopstatus_desc,
        command = "LOOP STATUS",
        summary = "Returns whether the loop is disabled, enabled, disconnected, or suspended.",
        authentication = false,
    )

    val commandLoopStop = CommandEntity(
        id = "LoopStop",
        name = R.string.cmd_loopstop_name,
        description = R.string.cmd_loopstop_desc,
        command = "LOOP STOP",
        summary = "LOOP STOP. LOOP DISABLE is an equivalent alias.",
        authentication = true,
    )

    val commandLoopSuspend = CommandEntity(
        id = "LoopSuspend",
        name = R.string.cmd_loopsuspend_name,
        description = R.string.cmd_loopsuspend_desc,
        command = "LOOP SUSPEND",
        summary = "LOOP SUSPEND 20 suspends the loop for 20 minutes.",
        authentication = true,
        params = listOf(CommandParam.Minute),
    )

    val commandLoopResume = CommandEntity(
        id = "LoopResume",
        name = R.string.cmd_loopresume_name,
        description = R.string.cmd_loopresume_desc,
        command = "LOOP RESUME",
        summary = "Resumes the suspended loop.",
        authentication = true,
    )

    val commandLoopClosed = CommandEntity(
        id = "LoopClosed",
        name = R.string.cmd_loopclosed_name,
        description = R.string.cmd_loopclosed_desc,
        command = "LOOP CLOSED",
        summary = "Sets the current running mode to Closed Loop.",
        authentication = true,
    )

    val commandLoopLgs = CommandEntity(
        id = "LoopLgs",
        name = R.string.cmd_looplgs_name,
        description = R.string.cmd_looplgs_desc,
        command = "LOOP LGS",
        summary = "Sets the current running mode to Low Glucose Suspend.",
        authentication = true,
    )

    // ============================== 大剂量与碳水 ==============================

    val commandBolus = CommandEntity(
        id = "Bolus",
        name = R.string.cmd_bolus_name,
        description = R.string.cmd_bolus_desc,
        command = "BOLUS",
        summary = "Supports BOLUS 1.2 and BOLUS 0.60 MEAL.",
        authentication = true,
        params = listOf(CommandParam.Bolus),
    )

    val commandCarbs = CommandEntity(
        id = "Carbs",
        name = R.string.cmd_carbs_name,
        description = R.string.cmd_carbs_desc,
        command = "CARBS",
        summary = "Supports CARBS 5 and CARBS 5 17:35/5:35PM.",
        authentication = true,
        params = listOf(CommandParam.Carbs),
    )

    val commandExtended = CommandEntity(
        id = "Extended",
        name = R.string.cmd_extended_name,
        description = R.string.cmd_extended_desc,
        command = "EXTENDED",
        summary = "EXTENDED 2 120 starts a 2U extended bolus for 120 minutes.",
        authentication = true,
        params = listOf(CommandParam.BolusAmount, CommandParam.Minute),
    )

    val commandExtendedStop = CommandEntity(
        id = "ExtendedStop",
        name = R.string.cmd_extendedstop_name,
        description = R.string.cmd_extendedstop_desc,
        command = "EXTENDED STOP",
        summary = "EXTENDED STOP. EXTENDED CANCEL is an equivalent alias.",
        authentication = true,
    )

    // ============================== 配置文件 ==============================

    val commandProfileStatus = CommandEntity(
        id = "ProfileStatus",
        name = R.string.cmd_profilestatus_name,
        description = R.string.cmd_profilestatus_desc,
        command = "PROFILE STATUS",
        summary = "Returns the current profile and percentage.",
        authentication = false,
    )

    val commandProfileList = CommandEntity(
        id = "ProfileList",
        name = R.string.cmd_profilelist_name,
        description = R.string.cmd_profilelist_desc,
        command = "PROFILE LIST",
        summary = "Returns the numbered list of profiles available in AAPS.",
        authentication = false,
    )

    val commandProfileSwitch = CommandEntity(
        id = "ProfileSwitch",
        name = R.string.cmd_profileswitch_name,
        description = R.string.cmd_profileswitch_desc,
        command = "PROFILE",
        summary = "Supports PROFILE 1 and PROFILE 2 30. Percentage must be between 30 and 250.",
        authentication = true,
        params = listOf(CommandParam.Profile),
    )

    // ============================== 临时目标 ==============================

    val commandTarget = CommandEntity(
        id = "Target",
        name = R.string.cmd_target_name,
        description = R.string.cmd_target_desc,
        command = "TARGET",
        summary = "Supports TARGET MEAL, TARGET ACTIVITY, and TARGET HYPO.",
        authentication = true,
        params = listOf(CommandParam.Target),
    )

    val commandTargetStop = CommandEntity(
        id = "TargetStop",
        name = R.string.cmd_targetstop_name,
        description = R.string.cmd_targetstop_desc,
        command = "TARGET STOP",
        summary = "TARGET STOP. TARGET CANCEL is an equivalent alias.",
        authentication = true,
    )

    // ============================== 其他 ==============================

    val commandRestart = CommandEntity(
        id = "Restart",
        name = R.string.cmd_restart_name,
        description = R.string.cmd_restart_desc,
        command = "RESTART",
        summary = "Restarts AAPS.",
        authentication = true,
    )

    val commandSmsStop = CommandEntity(
        id = "SmsStop",
        name = R.string.cmd_smsstop_name,
        description = R.string.cmd_smsstop_desc,
        command = "SMS STOP",
        summary = "SMS STOP. SMS DISABLE is an equivalent alias.",
        authentication = true,
    )

    val commandHelp = CommandEntity(
        id = "Help",
        name = R.string.cmd_help_name,
        description = R.string.cmd_help_desc,
        command = "HELP",
        params = listOf(CommandParam.HelpFunction),
        summary = "Returns all available SMS command groups.",
        authentication = false,
    )

    val commands = listOf(
        commandBg,
        commandCal,
        commandPump,
        commandPumpDisconnect,
        commandPumpConnect,
        commandTempBasal,
        commandTempBasalStop,
        commandLoopStatus,
        commandLoopStop,
        commandLoopSuspend,
        commandLoopResume,
        commandLoopClosed,
        commandLoopLgs,
        commandBolus,
        commandCarbs,
        commandExtended,
        commandExtendedStop,
        commandProfileStatus,
        commandProfileList,
        commandProfileSwitch,
        commandTarget,
        commandTargetStop,
        commandRestart,
        commandSmsStop,
        commandHelp,
    )

    /**
     * 根据稳定命令标识查找命令实体。
     */
    fun loadBy(id: String): CommandEntity? = commands.firstOrNull { it.id == id }
}
