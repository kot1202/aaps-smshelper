package t.apps.aapssmshelper.ui.compose.commands

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import t.apps.aapssmshelper.repositories.commands.CommandRepository

@HiltViewModel
class CommandsViewModel @Inject constructor(
    private val commandRepository: CommandRepository
) : ViewModel() {

    val commands = commandRepository.observeAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )
}
