package diy.apps.smshelper.repositories.impl

import android.content.Context
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import diy.apps.smshelper.tool.concurrent.AppExecutors
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import javax.inject.Inject

internal class RemoteDeviceRepositoryImpl @Inject constructor(
    context: Context,
    appExecutors: AppExecutors,
    appCoroutineScopes: AppCoroutineScopes,
) : BaseRepository(context, appExecutors, appCoroutineScopes),
    RemoteDeviceRepository {
    private val remoteDeviceDao = database.remoteDeviceDao()

    override fun observeAll(): Flow<List<RemoteDeviceEntity>> {
        return flow {
            emit(remoteDeviceDao.observeAll())
        }
    }

    override fun save(entity: RemoteDeviceEntity) {
        appCoroutineScopes.io.launch {
            if (entity.id == 0) {
                remoteDeviceDao.insert(entity)
            } else {
                remoteDeviceDao.update(entity)
            }
        }
    }

    override suspend fun loadBy(id: Int): RemoteDeviceEntity? {
        return remoteDeviceDao.queryBy(id)
    }

    override fun delete(entity: RemoteDeviceEntity) {
        appCoroutineScopes.io.launch {
            remoteDeviceDao.delete(entity)
        }
    }
}