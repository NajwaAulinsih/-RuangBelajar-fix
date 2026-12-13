package com.example.wawa_tia.explore

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.wawa_tia.R
import com.example.wawa_tia.databinding.ItemRoomBinding
import com.example.wawa_tia.model.StudyRoom

class RoomAdapter(private var rooms: List<StudyRoom>, private val onClick: (StudyRoom) -> Unit) : RecyclerView.Adapter<RoomAdapter.Holder>() {
    class Holder(val b: ItemRoomBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder =
        Holder(ItemRoomBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun getItemCount() = rooms.size
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val room = rooms[position]
        val context = holder.itemView.context
        val (symbol, color) = when {
            room.subject.contains("Basis Data", true) -> "▤" to R.color.soft_peach
            room.subject.contains("Statistika", true) -> "▥" to R.color.butter
            room.subject.contains("Jaringan", true) -> "◎" to R.color.teal
            room.subject.contains("IMK", true) -> "✧" to R.color.blue
            room.subject.contains("Matematika", true) -> "∑" to R.color.butter
            else -> "</>" to R.color.soft_peach
        }
        holder.b.tvRoomIcon.text = symbol
        holder.b.tvRoomIcon.textSize = if (symbol == "</>") 17f else 25f
        holder.b.iconTile.setCardBackgroundColor(ContextCompat.getColor(context, color))
        holder.b.tvTitle.text = room.title
        holder.b.tvSubtitle.text = "${room.members} anggota • ${room.online} online"
        holder.b.tvTags.text = room.tags
        holder.itemView.setOnClickListener { onClick(room) }
    }
    fun submit(list: List<StudyRoom>) { rooms = list; notifyDataSetChanged() }
}

