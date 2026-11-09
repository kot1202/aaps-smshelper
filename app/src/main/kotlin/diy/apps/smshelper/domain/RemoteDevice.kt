package diy.apps.smshelper.domain

import com.bastiaanjansen.otp.TOTPGenerator
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity

/**
 * 远程设备
 * */
class RemoteDevice(
    val entity: RemoteDeviceEntity
) {
    private val codeGenerator = TOTPGenerator.Builder(entity.secret)
        .build()

    val name: String
        get() = entity.name
    val phone: String
        get() = entity.phone
    val pin: String
        get() = entity.pin

    val code: String
        get() = codeGenerator.now()
}