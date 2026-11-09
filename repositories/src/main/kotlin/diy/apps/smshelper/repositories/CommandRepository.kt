package diy.apps.smshelper.repositories

import diy.apps.smshelper.repositories.entites.CommandEntity
import diy.apps.smshelper.repositories.entites.CommandParam
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CommandRepository @Inject constructor() {

    /**
     * 获取血糖状态
     * */
    val command_BG: CommandEntity = CommandEntity(
        id = "bg",
        name = "血糖状态",
        description = "获取当前的血糖状态。",
        command = "BG",
        summary = "last BG, delta, IOB (bolus and basal), COB Last BG: 5.6 4min ago, Delta: -0,2 mmol, IOB: 0.20U (Bolus: 0.10U Basal: 0.10U)",
        authentication = false
    )

    val command_CAL = CommandEntity(
        name = "校准血糖",
        description = "一些可以校准的血糖可以通过这条命令，发送后转达给xDrip进行校准血糖。",
        command = "CAL",
        summary = "Calibrate BG value",
        authentication = true,
        commandParams = listOf(
            CommandParam.Bg
        )
    )

    private val caches = listOf(
        command_BG,
        command_CAL,
    )

    fun loadBy(id: String): Flow<CommandEntity?> = flow {
        emit(caches.firstOrNull { it.id == id })
    }
}