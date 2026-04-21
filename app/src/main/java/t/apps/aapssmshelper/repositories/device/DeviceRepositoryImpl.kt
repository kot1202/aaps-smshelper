package t.apps.aapssmshelper.repositories.device

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import t.apps.aapssmshelper.domain.Device
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceEntity
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceEntityDao

internal class DeviceRepositoryImpl(
    private val remoteDeviceDao: DeviceEntityDao,
) : DeviceRepository {
    override fun observerAll(): Flow<List<Device>> = remoteDeviceDao.observeAll().map {
        it.map { entity ->
            entity.asRemoteDevice()
        }
    }

    override suspend fun save(device: Device) {
        val entity = device.asDeviceEntity()
        remoteDeviceDao.insert(entity)
    }

    private fun Device.asDeviceEntity(): DeviceEntity {
        return DeviceEntity(
            name = name,
            phone = phone,
            pin = pin,
            secret = "",
        )
    }

    private fun DeviceEntity.asRemoteDevice(): Device {
        return Device(
            name = name,
            phone = phone,
            pin = pin,
        )
    }
}