package diy.apps.smshelper.repositories

import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity
import kotlinx.coroutines.flow.Flow

interface RemoteDeviceRepository {

    fun observeAll(): Flow<List<RemoteDeviceEntity>>

    fun save(entity: RemoteDeviceEntity)

    suspend fun loadBy(id: Int): RemoteDeviceEntity?
    fun delete(entity: RemoteDeviceEntity)
}