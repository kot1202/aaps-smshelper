package diy.apps.smshelper.compose.editor

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.domain.secretKey
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity
import kotlinx.coroutines.launch

@HiltViewModel(
    assistedFactory = RemoteDeviceEditorViewModel.Factory::class
)
class RemoteDeviceEditorViewModel @AssistedInject constructor(
    @Assisted private val id: Int?,
    private val remoteDeviceRepository: RemoteDeviceRepository,
) : ViewModel() {
    val editing = id != null
    var loading by mutableStateOf(editing)
        private set
    var missing by mutableStateOf(false)
        private set
    var saving by mutableStateOf(false)
        private set
    var saved by mutableStateOf(false)
        private set
    var failed by mutableStateOf(false)
        private set
    var invalidSecret by mutableStateOf(false)
        private set
    var name by mutableStateOf("")
    var phone by mutableStateOf("")
    var pin by mutableStateOf("")
    var secret by mutableStateOf("")
        private set

    val validPin get() = pin.matches(Regex("[0-9]{3}"))
    val canSave get() = !loading && !missing && !saving && !saved && name.isNotBlank() &&
        phone.isNotBlank() && validPin && secret.isNotBlank() && !invalidSecret

    init {
        if (id != null) viewModelScope.launch {
            val device = runCatching { remoteDeviceRepository.loadBy(id) }.getOrNull()
            missing = device == null
            if (device != null) {
                name = device.name
                phone = device.phone
                pin = device.pin
                secret = device.secret
            }
            loading = false
        }
    }

    fun inputSecret(value: String) {
        secret = value
        invalidSecret = false
    }

    private fun validated(value: String) = runCatching {
        val device = RemoteDeviceEntity(id ?: 0, name.trim(), phone.trim(), pin, secretKey(value))
        require(RemoteDevice(device).code.length == 6)
        device
    }.getOrNull()

    fun importQr(value: String) {
        val device = value.takeIf { it.startsWith("otpauth://totp/") }?.let(::validated)
        if (device == null) invalidSecret = true else inputSecret(device.secret)
    }

    fun save() {
        if (!canSave) return
        val device = validated(secret)
        if (device == null) {
            invalidSecret = true
            return
        }
        saving = true
        failed = false
        viewModelScope.launch {
            try {
                remoteDeviceRepository.save(device)
                saved = true
            } catch (e: kotlinx.coroutines.CancellationException) {
                throw e
            } catch (_: Exception) {
                failed = true
            } finally {
                saving = false
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(itemId: Int?): RemoteDeviceEditorViewModel
    }
}
