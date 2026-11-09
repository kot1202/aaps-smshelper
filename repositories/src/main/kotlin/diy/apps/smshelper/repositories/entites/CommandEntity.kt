package diy.apps.smshelper.repositories.entites

import java.util.UUID

/**
 * 命令实体
 *
 * @param id 唯一标识
 * @param name 命令名称（非官方名称）
 * @param description 命令描述（非官方描述）
 * @param command 命令（官方名称）
 * @param summary 命令摘要（官方摘要）
 * @param authentication 是否需要认证
 * @param commandParams 命令参数
 * */
data class CommandEntity(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val command: String,
    val summary: String,
    val authentication: Boolean,
    val commandParams: List<CommandParam> = emptyList(),
)