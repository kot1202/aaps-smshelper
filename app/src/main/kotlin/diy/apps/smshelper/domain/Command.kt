package diy.apps.smshelper.domain

import diy.apps.smshelper.repositories.entites.CommandEntity

/**
 * @param name 命令名称
 * @param description 命令描述
 * */
open class Command(
    val entity: CommandEntity
) {
    val name: Int
        get() = entity.name
    val description: Int
        get() = entity.description
    val isAuth: Boolean
        get() = entity.authentication
}
