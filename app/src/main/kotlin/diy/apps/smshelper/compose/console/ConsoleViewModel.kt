package diy.apps.smshelper.compose.console

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.domain.CommandDetail
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.CommandRepository
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel(
    assistedFactory = ConsoleViewModel.Factory::class
)
class ConsoleViewModel @AssistedInject constructor(
    @Assisted private val deviceId: Int,
    @Assisted private val commandId: String,
    remoteDeviceRepository: RemoteDeviceRepository,
    commandRepository: CommandRepository,
) : ViewModel() {
    val command = commandRepository.loadBy(commandId)?.let(::CommandDetail)
    data class DeviceResult(val device: RemoteDevice?)

    val result = remoteDeviceRepository.observeAll()
        .map { rows -> DeviceResult(rows.firstOrNull { it.id == deviceId }?.let(::RemoteDevice)) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    @AssistedFactory
    interface Factory {
        fun create(deviceId: Int, commandId: String): ConsoleViewModel
    }
}
