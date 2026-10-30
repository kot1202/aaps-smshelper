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
            emit(
                listOf<RemoteDeviceEntity>(
                    RemoteDeviceEntity(
                        id = 1,
                        name = "Test",
                        phone = "1234567890",
                        pin = "258",
                        secret = "secret"
                    ),
                    RemoteDeviceEntity(
                        id = 2,
                        name = "Test2",
                        phone = "1234567890",
                        pin = "258",
                        secret = "secret"
                    ),
                    RemoteDeviceEntity(
                        id = 3,
                        name = "Test3",
                        phone = "1234567890",
                        pin = "258",
                        secret = "secret"
                    )
                )
            )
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
}