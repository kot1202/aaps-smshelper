package diy.apps.smshelper.domain

/**
 * 命令
 *
 * @param name 命令名称
 * @param description 命令描述
 * @param isAuth 是否需要认证
 * @param srcName 官方名字
 * @param srcDescription 官方返回描述
 * @param commandHeader 命令头
 * */
data class SrcCommand(
    val name: String,
    val description: String,
    val isAuth: Boolean,
    val srcName: String,
    val srcDescription: String,
    val commandHeader: String,
    val commandParams: List<CommandParam>
)


val Command_BG = SrcCommand(
    name = "BG",
    description = "Background",
    isAuth = false,
    srcName = "BG",
    srcDescription = "last BG, delta, IOB (bolus and basal), COB Last BG: 5.6 4min ago, Delta: -0,2 mmol, IOB: 0.20U (Bolus: 0.10U Basal: 0.10U)",
    commandHeader = "BG",
    commandParams = emptyList()
)

val Command_CAL = SrcCommand(
    name = "CAL",
    description = "BG Calibration",
    isAuth = true,
    srcName = "CAL 5.6/90",
    srcDescription = "Calibrate BG value",
    commandHeader = "CAL",
    commandParams = listOf(
        CommandParam.Bg
    )
)