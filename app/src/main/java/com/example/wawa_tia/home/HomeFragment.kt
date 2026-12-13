package com.example.wawa_tia.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wawa_tia.MainActivity
import com.example.wawa_tia.R
import com.example.wawa_tia.databinding.FragmentHomeBinding
import com.example.wawa_tia.explore.RoomAdapter
import com.example.wawa_tia.model.RoomCatalog
import com.example.wawa_tia.room.RoomDetailActivity

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return requireNotNull(_binding).root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val b = requireNotNull(_binding)
        val user = requireContext().getSharedPreferences("ruang_pref", 0).getString("username", "Mahasiswa")
        b.greeting.text = "Halo, ${user?.ifBlank { "Mahasiswa" } ?: "Mahasiswa"}!"
        val adapter = RoomAdapter(emptyList()) { room ->
            startActivity(Intent(requireContext(), RoomDetailActivity::class.java).putExtra("roomId", room.id))
        }
        b.rvRooms.layoutManager = LinearLayoutManager(requireContext())
        b.rvRooms.isNestedScrollingEnabled = false
        b.rvRooms.adapter = adapter
        var category = ""
        fun refresh() {
            val q = b.etSearch.text.toString().trim()
            val result = RoomCatalog.rooms.filter { room ->
                (category.isEmpty() || room.subject.contains(category, true)) &&
                (q.isEmpty() || room.title.contains(q, true) || room.subject.contains(q, true) || room.tags.contains(q, true))
            }
            adapter.submit(result.take(4))
        }
        b.homeCategories.setOnCheckedStateChangeListener { _, ids ->
            category = when (ids.firstOrNull()) {
                R.id.homeMobile -> "Pemrograman Mobile"
                R.id.homeBasis -> "Basis Data"
                R.id.homeStat -> "Statistika"
                else -> ""
            }
            refresh()
        }
        b.etSearch.doAfterTextChanged { refresh() }
        b.btnExplore.setOnClickListener { (requireActivity() as MainActivity).explore() }
        b.btnNotesShortcut.setOnClickListener { (requireActivity() as MainActivity).showNotes() }
        refresh()
    }
    override fun onDestroyView() { _binding?.rvRooms?.adapter = null; _binding = null; super.onDestroyView() }
}

