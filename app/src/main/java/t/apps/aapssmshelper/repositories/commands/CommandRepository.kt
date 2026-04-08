package t.apps.aapssmshelper.repositories.commands

import kotlinx.coroutines.flow.Flow
import t.apps.aapssmshelper.domain.Command

interface CommandRepository {
    fun observeAll(): Flow<List<Command>>
}