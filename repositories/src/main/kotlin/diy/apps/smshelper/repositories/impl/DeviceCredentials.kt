package diy.apps.smshelper.repositories.impl

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

internal object DeviceCredentials {
    private const val STORE = "AndroidKeyStore"
    private const val ALIAS = "smshelper.credentials.v1"
    private const val MODE = "AES/GCM/NoPadding"
    private const val IV_BYTES = 12

    private val key: SecretKey by lazy {
        val store = KeyStore.getInstance(STORE).apply { load(null) }
        store.getKey(ALIAS, null) as? SecretKey ?: KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES, STORE
        ).apply {
            init(KeyGenParameterSpec.Builder(
                ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            ).setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build())
        }.generateKey()
    }

    fun encrypt(device: RemoteDeviceEntity): RemoteDeviceEntity = device.copy(
        pin = seal(device.pin, "pin:" + device.phone),
        secret = seal(device.secret, "secret:" + device.phone)
    )

    fun decrypt(device: RemoteDeviceEntity): RemoteDeviceEntity = try {
        device.copy(
            pin = open(device.pin, "pin:" + device.phone),
            secret = open(device.secret, "secret:" + device.phone)
        )
    } catch (_: Exception) {
        // Keep the record editable after key loss, but disable authentication.
        device.copy(pin = "", secret = "")
    }

    private fun seal(value: String, context: String): String {
        val cipher = Cipher.getInstance(MODE)
        cipher.init(Cipher.ENCRYPT_MODE, key)
        cipher.updateAAD(context.toByteArray())
        val iv = cipher.iv
        check(iv.size == IV_BYTES)
        return Base64.encodeToString(iv + cipher.doFinal(value.toByteArray()), Base64.NO_WRAP)
    }

    private fun open(value: String, context: String): String {
        val bytes = Base64.decode(value, Base64.NO_WRAP)
        require(bytes.size >= IV_BYTES + 16)
        val cipher = Cipher.getInstance(MODE)
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(128, bytes, 0, IV_BYTES))
        cipher.updateAAD(context.toByteArray())
        return String(cipher.doFinal(bytes, IV_BYTES, bytes.size - IV_BYTES), Charsets.UTF_8)
    }
}
