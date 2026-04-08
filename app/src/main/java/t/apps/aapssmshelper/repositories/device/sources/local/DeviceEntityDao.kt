package t.apps.aapssmshelper.repositories.device.sources.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DeviceEntityDao {

    @Query("SELECT * FROM $TABLE_NAME_DEVICE")
    fun observeAll(): Flow<List<DeviceEntity>>

    @Insert
    suspend fun insert(entity: DeviceEntity)
}