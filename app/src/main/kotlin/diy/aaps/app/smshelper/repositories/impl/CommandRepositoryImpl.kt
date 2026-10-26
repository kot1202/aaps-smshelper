package diy.aaps.app.smshelper.repositories.impl

import diy.aaps.app.smshelper.repositories.CommandRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import diy.aaps.app.smshelper.domain.Command
import diy.aaps.app.smshelper.sources.local.command.CommandLocalSource

class CommandRepositoryImpl(
    private val localSource: CommandLocalSource
) : CommandRepository {
    override fun observeAll(): Flow<List<Command>> = flow {
        emit(localSource.commands)
    }
}