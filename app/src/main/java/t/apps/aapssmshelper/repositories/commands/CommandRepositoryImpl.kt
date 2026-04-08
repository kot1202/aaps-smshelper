package t.apps.aapssmshelper.repositories.commands

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import t.apps.aapssmshelper.domain.Command
import t.apps.aapssmshelper.repositories.commands.source.local.CommandLocalSource

class CommandRepositoryImpl(
    private val localSource: CommandLocalSource
) : CommandRepository {
    override fun observeAll(): Flow<List<Command>> = flow {
        emit(localSource.commands)
    }
}