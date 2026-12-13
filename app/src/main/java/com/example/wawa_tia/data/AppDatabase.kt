package com.example.wawa_tia.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.wawa_tia.data.dao.MessageDao
import com.example.wawa_tia.data.dao.NoteDao
import com.example.wawa_tia.data.entity.MessageEntity
import com.example.wawa_tia.data.entity.NoteEntity
@Database(entities=[NoteEntity::class,MessageEntity::class],version=2,exportSchema=false)
abstract class AppDatabase:RoomDatabase() {
 abstract fun noteDao():NoteDao
 abstract fun messageDao():MessageDao
 companion object { @Volatile private var instance:AppDatabase?=null
 fun getInstance(context:Context):AppDatabase = instance ?: synchronized(this) { instance ?: Room.databaseBuilder(context.applicationContext,AppDatabase::class.java,"ruangbelajar_database").build().also { instance=it } }
 }
}
