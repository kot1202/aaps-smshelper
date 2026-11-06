package diy.apps.smshelper.domain

sealed class CommandParam(
) {
    object Bg : CommandParam()
    object Minute : CommandParam()
    object TempBasal: CommandParam()
}