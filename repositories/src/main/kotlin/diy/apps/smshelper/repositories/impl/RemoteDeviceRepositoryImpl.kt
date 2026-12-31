package diy.apps.smshelper.repositories.impl

import android.content.Context
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import diy.apps.smshelper.tool.concurrent.AppExecutors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class RemoteDeviceRepositoryImpl @Inject constructor(
    context: Context,
    appExecutors: AppExecutors,
    appCoroutineScopes: AppCoroutineScopes,
) : BaseRepository(context, appExecutors, appCoroutineScopes),
    RemoteDeviceRepository {
    private val remoteDeviceDao = database.remoteDeviceDao()

    override fun observeAll(): Flow<List<RemoteDeviceEntity>> =
        remoteDeviceDao.observeAll()
            .map { rows -> rows.map(DeviceCredentials::decrypt) }
            .flowOn(Dispatchers.IO)

    override suspend fun save(entity: RemoteDeviceEntity) {
        val encrypted = withContext(Dispatchers.IO) { DeviceCredentials.encrypt(entity) }
        if (encrypted.id == 0) remoteDeviceDao.insert(encrypted)
        else check(remoteDeviceDao.update(encrypted) == 1)
    }

    override suspend fun loadBy(id: Int): RemoteDeviceEntity? = withContext(Dispatchers.IO) {
        remoteDeviceDao.queryBy(id)?.let(DeviceCredentials::decrypt)
    }

    override fun delete(entity: RemoteDeviceEntity) {
        appCoroutineScopes.io.launch {
            remoteDeviceDao.delete(entity)
        }
    }
}
