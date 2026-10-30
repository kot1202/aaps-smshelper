package diy.apps.smshelper.repositories.database.entites

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import diy.apps.smshelper.repositories.database.Tables

@Entity(
    tableName = Tables.REMOTE_DEVICE
)
data class RemoteDeviceEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo("id") val id: Int = 0,
    @ColumnInfo("name") val name: String,
    @ColumnInfo("phone") val phone: String,
    @ColumnInfo("pin") val pin: String,
    @ColumnInfo("secret") val secret: String
)
