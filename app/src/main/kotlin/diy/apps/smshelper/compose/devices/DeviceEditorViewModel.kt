package diy.apps.smshelper.compose.devices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.domain.Device
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DeviceEditorViewModel @Inject constructor(
    private val deviceRepository: RemoteDeviceRepository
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

    }
}