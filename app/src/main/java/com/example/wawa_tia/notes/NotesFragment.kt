package com.example.wawa_tia.notes

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wawa_tia.data.AppDatabase
import com.example.wawa_tia.data.entity.NoteEntity
import com.example.wawa_tia.databinding.FragmentNoteBinding
import kotlinx.coroutines.launch

class NotesFragment : Fragment() {
    private var _binding: FragmentNoteBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: NoteAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNoteBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = NoteAdapter(emptyList()) { note ->
            AlertDialog.Builder(requireContext())
                .setTitle("Hapus catatan?")
                .setMessage("Catatan ini akan dihapus dari perangkat.")
                .setNegativeButton("Batal", null)
                .setPositiveButton("Hapus") { _, _ ->
                    viewLifecycleOwner.lifecycleScope.launch {
                        AppDatabase.getInstance(requireContext()).noteDao().delete(note)
                        loadNotes()
                    }
                }.show()
        }
        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotes.adapter = adapter
        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(requireContext(), NoteFormActivity::class.java))
        }
    }
    override fun onResume() {
        super.onResume()
        if (_binding != null) viewLifecycleOwner.lifecycleScope.launch { loadNotes() }
    }
    private suspend fun loadNotes() {
        val notes = AppDatabase.getInstance(requireContext()).noteDao().getAll()
        adapter.submit(notes)
    }
    override fun onDestroyView() {
        binding.rvNotes.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
