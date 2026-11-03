package diy.apps.smshelper.domain

import kotlinx.serialization.Serializable

/**
 * 远程设备列表
 * */
@Serializable
object NavRemoteDevices

/**
 * 远程设备编辑
 *
 * @param id 编辑的设备id
 * */
@Serializable
data class NavRemoteDeviceEditor(
    val id: Int?
)

@Serializable
object NavQrScanner {
}