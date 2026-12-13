package com.example.wawa_tia.room

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wawa_tia.databinding.ActivityRoomDetailBinding
import com.example.wawa_tia.model.RoomCatalog
import com.example.wawa_tia.util.applySafeInsets

class RoomDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val b = ActivityRoomDetailBinding.inflate(layoutInflater)
        setContentView(b.root)
        applySafeInsets()
        val room = RoomCatalog.find(intent.getIntExtra("roomId", 1))
        b.toolbar.setNavigationOnClickListener { finish() }
        b.tvRoomCategory.text = room.subject.uppercase()
        b.roomTitle.text = room.title
        b.roomInfo.text = "${room.members} anggota • ${room.online} online"
        b.tvRoomTags.text = room.tags
        b.description.text = "Room ini untuk mahasiswa yang sedang mempelajari ${room.subject}. Diskusikan materi, tanyakan tugas, dan berbagi sumber belajar bersama agar lebih mudah dipahami."
        val prefs = getSharedPreferences("joined_rooms", MODE_PRIVATE)
        fun updateButton() {
            b.btnJoin.text = if (prefs.getBoolean("joined_${room.id}", false)) "Buka Room Chat →" else "Gabung Room →"
        }
        updateButton()
        b.btnJoin.setOnClickListener {
            prefs.edit().putBoolean("joined_${room.id}", true).apply()
            updateButton()
            startActivity(Intent(this, RoomChatActivity::class.java).putExtra("roomId", room.id))
        }
    }
}

