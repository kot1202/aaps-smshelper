package diy.apps.smshelper.repositories.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RemoteDeviceDao {

    @Insert
    suspend fun insert(entity: RemoteDeviceEntity)

    @Update
    suspend fun update(entity: RemoteDeviceEntity): Int

    @Query("SELECT * FROM remote_device")
    fun observeAll(): Flow<List<RemoteDeviceEntity>>

    @Query("SELECT * FROM remote_device WHERE id = :id")
    suspend fun queryBy(id: Int): RemoteDeviceEntity?

    @Delete
    suspend fun delete(entity: RemoteDeviceEntity)
}
