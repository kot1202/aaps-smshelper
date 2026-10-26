package diy.aaps.app.smshelper.repositories

import kotlinx.coroutines.flow.Flow
import diy.aaps.app.smshelper.domain.Device

interface DeviceRepository {

    fun observerAll(): Flow<List<Device>>

    suspend fun save(device: Device)
}