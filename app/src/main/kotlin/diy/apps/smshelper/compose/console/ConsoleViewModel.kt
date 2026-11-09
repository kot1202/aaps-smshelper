package diy.apps.smshelper.compose.console

import android.util.Log
import androidx.lifecycle.ViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.CommandRepository
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@HiltViewModel(
    assistedFactory = ConsoleViewModel.Factory::class
)
class ConsoleViewModel @AssistedInject constructor(
    @Assisted private val deviceId: Int,
    @Assisted private val commandId: String,
    private val appCoroutineScopes: AppCoroutineScopes,
    private val remoteDeviceRepository: RemoteDeviceRepository,
    private val commandRepository: CommandRepository,
) : ViewModel() {
    fun sendSmsForCommand() {
        //TODO 发送命令短信
    }

    private val _device: MutableStateFlow<RemoteDevice?> = MutableStateFlow(null)
    val device: MutableStateFlow<RemoteDevice?> = _device

    init {
        Log.d("ConsoleViewModel", "Initialized with deviceId: $deviceId, commandId: $commandId")
        appCoroutineScopes.io.launch {
            val entity = remoteDeviceRepository.loadBy(deviceId)
            if (null != entity) {
                _device.value = RemoteDevice(entity)
            }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(deviceId: Int, commandId: String): ConsoleViewModel
    }
}