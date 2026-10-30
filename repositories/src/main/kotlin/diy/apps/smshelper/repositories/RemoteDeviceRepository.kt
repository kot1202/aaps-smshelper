package diy.apps.smshelper.repositories

import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity

interface RemoteDeviceRepository {

    fun save(entity: RemoteDeviceEntity)
}