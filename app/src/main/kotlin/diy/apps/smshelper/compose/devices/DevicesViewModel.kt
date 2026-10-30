package diy.apps.smshelper.compose.devices

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import javax.inject.Inject

@HiltViewModel
class DevicesViewModel @Inject constructor(
    private val deviceRepository: RemoteDeviceRepository
) : ViewModel() {

//    val devices = deviceRepository.observerAll().stateIn(
//        scope = viewModelScope,
//        started = SharingStarted.WhileSubscribed(5000L),
//        initialValue = emptyList()
//    )
}