package t.apps.aapssmshelper.ui.compose.devices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import t.apps.aapssmshelper.domain.Device
import t.apps.aapssmshelper.repositories.device.DeviceRepository
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceEntity
import javax.inject.Inject

@HiltViewModel
class DeviceEditorViewModel @Inject constructor(
    private val deviceRepository: DeviceRepository
) : ViewModel() {
    private val _deviceName = MutableStateFlow("")
    val deviceName: StateFlow<String> = _deviceName

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber

    private val _pin = MutableStateFlow("")
    val pin: StateFlow<String> = _pin
    fun updateDeviceName(name: String) {
        viewModelScope.launch {
            _deviceName.emit(name)
        }
    }

    fun updatePhoneNumber(phoneNumber: String) {
        viewModelScope.launch {
            _phoneNumber.emit(phoneNumber)
        }
    }

    fun updatePin(pin: String) {
        viewModelScope.launch {
            _pin.emit(pin)
        }
    }

    fun save() {
        val entity = Device(
            name = deviceName.value,
            phone = phoneNumber.value,
            pin = pin.value,
        )
        viewModelScope.launch {
            deviceRepository.save(entity)
        }
    }
}