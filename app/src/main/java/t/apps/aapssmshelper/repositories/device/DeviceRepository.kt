package t.apps.aapssmshelper.repositories.device

import kotlinx.coroutines.flow.Flow
import t.apps.aapssmshelper.domain.Device

interface DeviceRepository {

    fun observerAll(): Flow<List<Device>>

    suspend fun save(device: Device)
}