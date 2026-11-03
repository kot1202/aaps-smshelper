package diy.apps.smshelper.domain

import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity

/**
 * 远程设备
 * */
class RemoteDevice(
    val entity: RemoteDeviceEntity
) {
    val name: String
        get() = entity.name
    val phone: String
        get() = entity.phone
    val pin: String
        get() = entity.pin
}