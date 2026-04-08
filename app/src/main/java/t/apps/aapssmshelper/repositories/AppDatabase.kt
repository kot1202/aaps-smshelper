package t.apps.aapssmshelper.repositories

import androidx.room.Database
import androidx.room.RoomDatabase
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceEntity
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceEntityDao


@Database(
    entities = [
        DeviceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun remoteDeviceDao(): DeviceEntityDao
}