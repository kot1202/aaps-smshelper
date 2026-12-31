package diy.apps.smshelper.domain

import com.bastiaanjansen.otp.TOTPGenerator
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity

/**
 * 远程设备
 * */
class RemoteDevice(
    val entity: RemoteDeviceEntity
) {
    private val codeGenerator = lazy { TOTPGenerator.Builder(secretKey(entity.secret)).build() }

    val name: String
        get() = entity.name
    val phone: String
        get() = entity.phone
    val pin: String
        get() = entity.pin

    val code: String
        get() = codeGenerator.value.now()
}

fun secretKey(raw: String): String {
    val input = raw.trim()
    val key = if (input.startsWith("otpauth://")) {
        val uri = android.net.Uri.parse(input)
        require(uri.host == "totp" && uri.getQueryParameter("issuer") == "AndroidAPS")
        requireNotNull(uri.getQueryParameter("secret"))
    } else input
    return key.uppercase().also { require(it.matches(Regex("[A-Z2-7]+=*"))) }
}
