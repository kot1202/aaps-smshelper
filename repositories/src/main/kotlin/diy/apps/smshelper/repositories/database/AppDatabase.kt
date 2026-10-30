package diy.apps.smshelper.repositories.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import diy.apps.smshelper.repositories.database.dao.RemoteDeviceDao
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity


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
        private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                buildDatabase(context)
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            instance = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
                .build()
            return instance!!
        }
    }
}