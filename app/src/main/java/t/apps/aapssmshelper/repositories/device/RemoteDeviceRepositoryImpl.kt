package t.apps.aapssmshelper.repositories.device

import kotlinx.coroutines.flow.Flow
import t.apps.aapssmshelper.domain.RemoteDevice
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceDao
import t.apps.aapssmshelper.repositories.device.sources.local.LocalDevice

internal class RemoteDeviceRepositoryImpl(
    private val remoteDeviceDao: DeviceDao,
) : RemoteDeviceRepository {
    suspend fun getDeviceStream(): Flow<List<LocalDevice>> = remoteDeviceDao.observeAll()
    override suspend fun save(device: RemoteDevice) {
        // TODO : IMPL
    }
}