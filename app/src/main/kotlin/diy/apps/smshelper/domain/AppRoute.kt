package diy.apps.smshelper.domain

import kotlinx.serialization.Serializable

/**
 * 远程设备列表
 * */
@Serializable
object NavRemoteDevices

/**
 * 远程设备编辑
 * */
@Serializable
data class NavRemoteDeviceEditor(
    val deviceId: Int? = null
)

