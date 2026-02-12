package t.apps.aapssmshelper.repositories.device

import t.apps.aapssmshelper.domain.RemoteDevice

interface RemoteDeviceRepository {

    suspend fun save(device: RemoteDevice)
}