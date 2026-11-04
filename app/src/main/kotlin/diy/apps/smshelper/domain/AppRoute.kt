package diy.apps.smshelper.domain

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * 远程设备列表
 * */
@Serializable
object NavRemoteDevices : NavKey

/**
 * 远程设备编辑
 *
 * @param id 编辑的设备id
 * */
@Serializable
data class NavRemoteDeviceEditor(
    val id: Int?
) : NavKey

@Serializable
object NavQrScanner : NavKey {
}

@Serializable
object NavConsole : NavKey

@Serializable
object NavCommands : NavKey
