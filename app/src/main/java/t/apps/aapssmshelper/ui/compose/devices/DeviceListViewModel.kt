package t.apps.aapssmshelper.ui.compose.devices

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import t.apps.aapssmshelper.repositories.device.RemoteDeviceRepository
import t.apps.aapssmshelper.utils.AppCoroutineScopes
import javax.inject.Inject

@HiltViewModel
class DeviceListViewModel @Inject constructor(
    private val appCoroutineScopes: AppCoroutineScopes,
    private val remoteDeviceRepository: RemoteDeviceRepository
) : ViewModel() {


}