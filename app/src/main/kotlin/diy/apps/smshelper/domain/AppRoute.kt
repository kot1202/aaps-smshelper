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
data class NavQrScanner(
    val resultKey: String,
) : NavKey {
}

@Serializable
data class NavConsole(
    val deviceId: Int,
    val commandId: String,
) : NavKey

@Serializable
data class NavCommands(
    val deviceId: Int
) : NavKey

@Serializable
data class NavOkCancelDialog(
    val resultKey: String,
    val title: String = "",
    val message: String = "",
) : NavKey

@Serializable
data class NavTipDialog(
    val title: String,
    val message: String,
    val confirmText: String,
) : NavKey
