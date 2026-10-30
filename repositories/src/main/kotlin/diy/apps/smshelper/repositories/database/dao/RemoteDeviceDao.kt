package diy.apps.smshelper.repositories.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import diy.apps.smshelper.repositories.database.entites.RemoteDeviceEntity

@Dao
interface RemoteDeviceDao {

    @Insert
    suspend fun insert(entity: RemoteDeviceEntity)

    @Update
    suspend fun update(entity: RemoteDeviceEntity)
}