package diy.aaps.app.smshelper.repositories

import kotlinx.coroutines.flow.Flow
import diy.aaps.app.smshelper.domain.Command

interface CommandRepository {
    fun observeAll(): Flow<List<Command>>
}