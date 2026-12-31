package diy.apps.smshelper.compose.commands

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.domain.Command
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.CommandRepository
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class CommandsViewModel @Inject constructor(
    repository: CommandRepository,
    devices: RemoteDeviceRepository,
) : ViewModel() {
    val commands = repository.commands.map(::Command)
    val devices = devices.observeAll().map { rows -> rows.map(::RemoteDevice) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}
