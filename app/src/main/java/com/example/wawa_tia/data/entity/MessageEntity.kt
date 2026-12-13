package com.example.wawa_tia.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName="messages") data class MessageEntity(@PrimaryKey(autoGenerate=true) val id:Int=0,val roomId:Int,val sender:String,val body:String,val createdAt:Long=System.currentTimeMillis())
