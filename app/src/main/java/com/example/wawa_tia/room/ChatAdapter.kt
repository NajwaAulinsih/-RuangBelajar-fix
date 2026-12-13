package com.example.wawa_tia.room
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wawa_tia.data.entity.MessageEntity
import com.example.wawa_tia.databinding.ItemMessageBinding
class ChatAdapter(private var messages:List<MessageEntity>):RecyclerView.Adapter<ChatAdapter.Holder>() {
 class Holder(val b:ItemMessageBinding):RecyclerView.ViewHolder(b.root)
 override fun onCreateViewHolder(p:ViewGroup,t:Int)=Holder(ItemMessageBinding.inflate(LayoutInflater.from(p.context),p,false))
 override fun getItemCount()=messages.size
 override fun onBindViewHolder(h:Holder,p:Int){val m=messages[p];h.b.tvSender.text=m.sender;h.b.tvBody.text=m.body}
 fun submit(data:List<MessageEntity>){messages=data;notifyDataSetChanged()}
}
