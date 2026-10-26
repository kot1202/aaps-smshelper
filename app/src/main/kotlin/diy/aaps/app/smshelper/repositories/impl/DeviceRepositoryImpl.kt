package diy.aaps.app.smshelper.repositories.impl

import diy.aaps.app.smshelper.repositories.DeviceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import diy.aaps.app.smshelper.domain.Device
import diy.aaps.app.smshelper.sources.local.device.DeviceEntity
import diy.aaps.app.smshelper.sources.local.device.DeviceEntityDao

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