package diy.apps.smshelper.repositories.entites

/**
 * AAPS 短信命令所需的参数类型。
 */
sealed class CommandParam {

    /** CGM 校准值，单位由 AAPS 当前血糖单位决定。 */
    data object Bg : CommandParam()

    /** 分钟数，用于断开泵、暂停闭环或设置持续时间。 */
    data object Minute : CommandParam()

    /** 临时基础率，支持绝对值、百分比和可选持续时间。 */
    data object TempBasal : CommandParam()

    /** 普通大剂量，包含剂量及可选的 MEAL 标识。 */
    data object Bolus : CommandParam()

    /** 仅包含胰岛素剂量，不附带 MEAL 标识。 */
    data object BolusAmount : CommandParam()

    /** 碳水克数及可选记录时间。 */
    data object Carbs : CommandParam()

    /** 配置文件编号及可选百分比。 */
    data object Profile : CommandParam()

    /** 临时目标类型：MEAL、ACTIVITY 或 HYPO。 */
    data object Target : CommandParam()

    /** HELP 命令需要查询的命令分组名称。 */
    data object HelpFunction : CommandParam()
}
