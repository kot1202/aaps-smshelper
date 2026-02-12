package t.apps.aapssmshelper.repositories

import androidx.room.Database
import androidx.room.RoomDatabase
import t.apps.aapssmshelper.repositories.device.sources.local.LocalDevice
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceDao


@Database(
    entities = [
        LocalDevice::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun remoteDeviceDao(): DeviceDao
}