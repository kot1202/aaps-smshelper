package diy.apps.smshelper.repositories.entites

sealed class CommandParam {

    object Bg : CommandParam()
    object Bolus : CommandParam()
}