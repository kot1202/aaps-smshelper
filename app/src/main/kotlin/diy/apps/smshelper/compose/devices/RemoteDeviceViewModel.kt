package diy.apps.smshelper.compose.devices

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class RemoteDeviceViewModel @Inject constructor(
    private val remoteDeviceRepository: RemoteDeviceRepository
) : ViewModel() {
    fun delete(device: RemoteDevice) {
        remoteDeviceRepository.delete(device.entity)
    }

    val items: StateFlow<List<RemoteDevice>> = remoteDeviceRepository.observeAll()
        .map {
            it.map { entity -> RemoteDevice(entity) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())
}