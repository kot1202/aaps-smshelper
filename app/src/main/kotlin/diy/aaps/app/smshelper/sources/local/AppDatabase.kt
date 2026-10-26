package diy.aaps.app.smshelper.sources.local

import androidx.room.Database
import androidx.room.RoomDatabase
import diy.aaps.app.smshelper.sources.local.device.DeviceEntity
import diy.aaps.app.smshelper.sources.local.device.DeviceEntityDao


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