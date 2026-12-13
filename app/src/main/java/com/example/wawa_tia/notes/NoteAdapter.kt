package com.example.wawa_tia.notes
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wawa_tia.data.entity.NoteEntity
import com.example.wawa_tia.databinding.ItemNoteBinding
class NoteAdapter(private var data:List<NoteEntity>,private val delete:(NoteEntity)->Unit):RecyclerView.Adapter<NoteAdapter.Holder>(){
 class Holder(val b:ItemNoteBinding):RecyclerView.ViewHolder(b.root)
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=Holder(ItemNoteBinding.inflate(LayoutInflater.from(p.context),p,false))
 override fun getItemCount()=data.size
 override fun onBindViewHolder(h:Holder,p:Int){val n=data[p];h.b.tvTitle.text=n.title;h.b.tvContent.text=n.content;h.b.btnDelete.setOnClickListener{delete(n)}}
 fun submit(items:List<NoteEntity>){data=items;notifyDataSetChanged()}
}
