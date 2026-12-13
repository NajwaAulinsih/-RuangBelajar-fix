package com.example.wawa_tia.referensi
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wawa_tia.data.model.Referensi
import com.example.wawa_tia.databinding.ItemReferensiBinding
class ReferensiAdapter(private val edit: (Referensi)->Unit, private val delete: (Referensi)->Unit): RecyclerView.Adapter<ReferensiAdapter.Holder>() {
 private var items = emptyList<Referensi>()
 class Holder(val b: ItemReferensiBinding): RecyclerView.ViewHolder(b.root)
 override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(ItemReferensiBinding.inflate(LayoutInflater.from(parent.context),parent,false))
 override fun getItemCount() = items.size
 override fun onBindViewHolder(holder: Holder, position: Int) { val item=items[position]; holder.b.tvJudul.text=item.judul; holder.b.tvPenulis.text=item.penulis; holder.b.btnEdit.setOnClickListener{edit(item)}; holder.b.btnDelete.setOnClickListener{delete(item)} }
 fun update(data: List<Referensi>) { items=data; notifyDataSetChanged() }
}
