package com.example.wawa_tia.data.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.wawa_tia.data.entity.MessageEntity
@Dao interface MessageDao { @Query("SELECT * FROM messages WHERE roomId = :roomId ORDER BY createdAt ASC, id ASC") suspend fun forRoom(roomId:Int):List<MessageEntity>
 @Insert suspend fun insert(message:MessageEntity)
 @Query("SELECT COUNT(*) FROM messages WHERE roomId = :roomId") suspend fun count(roomId:Int):Int
}
