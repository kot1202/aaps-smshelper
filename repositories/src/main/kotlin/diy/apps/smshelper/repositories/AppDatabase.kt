package diy.apps.smshelper.repositories

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import diy.apps.smshelper.repositories.dao.RemoteDeviceDao
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity


@Database(
    entities = [
        RemoteDeviceEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun remoteDeviceDao(): RemoteDeviceDao

    internal companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext, AppDatabase::class.java, "remote_devices.db"
                ).build().also { instance = it }
            }
    }
}
