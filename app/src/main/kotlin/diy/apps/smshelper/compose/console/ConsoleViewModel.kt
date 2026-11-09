package diy.apps.smshelper.compose.console

import android.util.Log
import androidx.lifecycle.ViewModel
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel(
    assistedFactory = ConsoleViewModel.Factory::class
)
class ConsoleViewModel @AssistedInject constructor(
    @Assisted private val deviceId: Int,
    @Assisted private val commandId: String,
) : ViewModel() {

    init {
        Log.d("ConsoleViewModel", "Initialized with deviceId: $deviceId, commandId: $commandId")
    }

    @AssistedFactory
    interface Factory {
        fun create(deviceId: Int, commandId: String): ConsoleViewModel
    }
}