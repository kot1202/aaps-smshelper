package diy.apps.smshelper.compose.editor

import android.text.TextUtils
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RemoteDeviceEditorViewModel @Inject constructor(
    private val remoteDeviceRepository: RemoteDeviceRepository,
    private val appCoroutineScopes: AppCoroutineScopes,
) : ViewModel() {
    private val _old: MutableStateFlow<RemoteDeviceEntity?> = MutableStateFlow(null)

    private val _name: MutableStateFlow<String> = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _phone: MutableStateFlow<String> = MutableStateFlow("")
    val phone: StateFlow<String> = _phone

    private val _pin: MutableStateFlow<String> = MutableStateFlow("")
    val pin: StateFlow<String> = _pin

    private val _secret: MutableStateFlow<String> = MutableStateFlow("")
    val secret: StateFlow<String> = _secret

    private val _nameError: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val nameError: StateFlow<Boolean> = _nameError

    private val _phoneError: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val phoneError: StateFlow<Boolean> = _phoneError

    private val _pinError: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val pinError: StateFlow<Boolean> = _pinError

    private val _secretError: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val secretError: StateFlow<Boolean> = _secretError


    /**
     * 可以被保存吗？
     * */
    val canSaved: StateFlow<Boolean> = combine(
        _old,
        _name,
        _phone,
        _pin,
        _secret
    ) { old, name, phone, pin, secret ->
        _nameError.value = TextUtils.isEmpty(name)
        _phoneError.value = TextUtils.isEmpty(phone)
        _pinError.value = TextUtils.isEmpty(pin)
        _secretError.value = TextUtils.isEmpty(secret)
        var isValidEditing = !_nameError.value
                && !_phoneError.value
                && !_pinError.value
                && !_secretError.value
        if (null != old) {
            isValidEditing && (old.name != name || old.phone != phone || old.pin != pin || old.secret != secret)
        } else {
            isValidEditing
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        false
    )

    fun inputName(name: String) {
        _name.value = name
    }

    fun inputPhone(phone: String) {
        _phone.value = phone
    }

    fun inputPin(pin: String) {
        _pin.value = pin
    }

    fun inputSecret(secret: String) {
        _secret.value = secret
    }

    fun save() {
        val entity = _old.value?.copy(
            name = _name.value,
            phone = _phone.value,
            pin = _pin.value,
            secret = _secret.value
        ) ?: RemoteDeviceEntity(
            name = _name.value,
            phone = _phone.value,
            pin = _pin.value,
            secret = _secret.value
        )
        remoteDeviceRepository.save(entity)
        resetEditor()
    }

    fun editBy(id: Int?) {
        if (null == id) {
            resetEditor()
        } else {
            appCoroutineScopes.io.launch {
                val entity = remoteDeviceRepository.loadBy(id)!!
                _old.value = entity
                _name.value = entity.name
                _phone.value = entity.phone
                _pin.value = entity.pin
                _secret.value = entity.secret
            }
        }
    }

    private fun resetEditor() {
        _old.value = null
        _name.value = ""
        _phone.value = ""
        _pin.value = ""
        _secret.value = ""
    }
}