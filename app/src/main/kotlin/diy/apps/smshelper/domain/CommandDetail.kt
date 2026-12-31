package diy.apps.smshelper.domain

import diy.apps.smshelper.repositories.entites.CommandEntity
import diy.apps.smshelper.repositories.entites.CommandParam

/**
 * @param name 命令名称
 * @param description 命令描述
 * */
class CommandDetail(
    entity: CommandEntity
) : Command(entity) {

    val params: List<CommandParam>
        get() = entity.params

    val needBg: Boolean
        get() = params.contains(CommandParam.Bg)

    val needBolus: Boolean
        get() = params.contains(CommandParam.Bolus)
}