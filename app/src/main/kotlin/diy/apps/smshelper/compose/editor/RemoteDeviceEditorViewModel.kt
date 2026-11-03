package diy.apps.smshelper.compose.editor

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import javax.inject.Inject

@HiltViewModel
class RemoteDeviceEditorViewModel @Inject constructor(
    private val remoteDeviceRepository: RemoteDeviceRepository,
) : ViewModel() {

}