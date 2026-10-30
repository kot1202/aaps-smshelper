package diy.apps.smshelper.compose.remotedevices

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

    val items: StateFlow<List<RemoteDevice>> = remoteDeviceRepository.observeAll()
        .map {
            it.map { remoteDeviceEntity -> RemoteDevice(remoteDeviceEntity) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())
}