package com.example.wawa_tia.explore

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wawa_tia.R
import com.example.wawa_tia.databinding.FragmentExploreBinding
import com.example.wawa_tia.model.RoomCatalog
import com.example.wawa_tia.room.RoomDetailActivity
import com.google.android.material.tabs.TabLayout

class ExploreFragment : Fragment() {
    private var _binding: FragmentExploreBinding? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return requireNotNull(_binding).root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val b = requireNotNull(_binding)
        val adapter = RoomAdapter(emptyList()) { room ->
            startActivity(Intent(requireContext(), RoomDetailActivity::class.java).putExtra("roomId", room.id))
        }
        b.rvRooms.layoutManager = LinearLayoutManager(requireContext())
        b.rvRooms.adapter = adapter
        listOf("Terbaru", "Paling Aktif", "Populer").forEach { b.tabSort.addTab(b.tabSort.newTab().setText(it)) }
        fun refresh() {
            val q = b.etSearch.text.toString().trim()
            val subject = when (b.exploreCategories.checkedChipId) {
                R.id.exploreMobile -> "Pemrograman Mobile"
                R.id.exploreBasis -> "Basis Data"
                R.id.exploreStat -> "Statistika"
                else -> ""
            }
            val rooms = RoomCatalog.rooms.filter { room ->
                (subject.isEmpty() || room.subject.contains(subject, true)) &&
                (q.isEmpty() || room.title.contains(q, true) || room.subject.contains(q, true) || room.tags.contains(q, true))
            }
            adapter.submit(when (b.tabSort.selectedTabPosition) {
                1 -> rooms.sortedByDescending { it.online }
                2 -> rooms.sortedByDescending { it.members }
                else -> rooms
            })
        }
        b.etSearch.doAfterTextChanged { refresh() }
        b.exploreCategories.setOnCheckedStateChangeListener { _, _ -> refresh() }
        b.tabSort.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) { refresh() }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
        refresh()
    }
    override fun onDestroyView() { _binding?.rvRooms?.adapter = null; _binding = null; super.onDestroyView() }
}

