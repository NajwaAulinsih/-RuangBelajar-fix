package com.example.wawa_tia.notes

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.wawa_tia.data.AppDatabase
import com.example.wawa_tia.data.entity.NoteEntity
import com.example.wawa_tia.databinding.ActivityNoteFormBinding
import com.example.wawa_tia.util.applySafeInsets
import kotlinx.coroutines.launch

class NoteFormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityNoteFormBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySafeInsets()
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnSaveNote.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val content = binding.etContent.text.toString().trim()
            if (title.isBlank() || content.isBlank()) {
                Toast.makeText(this, "Isi judul dan isi catatan!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            binding.btnSaveNote.isEnabled = false
            lifecycleScope.launch {
                try {
                    AppDatabase.getInstance(this@NoteFormActivity).noteDao()
                        .insert(NoteEntity(title = title, content = content))
                    finish()
                } catch (e: Exception) {
                    binding.btnSaveNote.isEnabled = true
                    Toast.makeText(this@NoteFormActivity, "Gagal menyimpan catatan", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
