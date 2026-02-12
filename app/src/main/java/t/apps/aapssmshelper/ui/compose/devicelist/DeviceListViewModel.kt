package t.apps.aapssmshelper.ui.compose.devicelist

import android.util.Log
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import t.apps.aapssmshelper.repositories.device.RemoteDeviceRepository
import t.apps.aapssmshelper.utils.AppCoroutineScopes
import javax.inject.Inject

@HiltViewModel
class DeviceListViewModel @Inject constructor(
    private val appCoroutineScopes: AppCoroutineScopes,
    private val remoteDeviceRepository: RemoteDeviceRepository
) : ViewModel() {

    private val _progress = MutableSharedFlow<Float>(1)
    val progress: Flow<Float> = _progress

    private val progressJob: Job = appCoroutineScopes.io.launch {
        while (true) {
            val s = System.currentTimeMillis() % 30000
//            // 百分比
            val p = s.toFloat() / 30000f
            _progress.emit(p)
            delay(100L)
        }
    }

    override fun onCleared() {
        super.onCleared()
        progressJob.cancel()
        Log.d("DeviceListViewModel", "onCleared")
    }
}