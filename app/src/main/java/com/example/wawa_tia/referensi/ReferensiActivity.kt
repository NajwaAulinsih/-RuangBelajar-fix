package com.example.wawa_tia.referensi
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wawa_tia.R
import com.example.wawa_tia.data.api.RetrofitClient
import com.example.wawa_tia.data.model.Referensi
import com.example.wawa_tia.databinding.ActivityReferensiBinding
import com.example.wawa_tia.util.applySafeInsets
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
class ReferensiActivity: AppCompatActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContentView(R.layout.activity_referensi_host); applySafeInsets(); if(savedInstanceState==null) supportFragmentManager.beginTransaction().replace(R.id.referensiHost, ReferensiFragment()).commit() }
}
class ReferensiFragment: Fragment(R.layout.activity_referensi) {
 private var binding: ActivityReferensiBinding?=null
 private lateinit var adapter: ReferensiAdapter
 override fun onViewCreated(view: android.view.View, savedInstanceState: Bundle?) {
  val b=ActivityReferensiBinding.bind(view); binding=b
  b.toolbar.setNavigationIcon(R.drawable.ic_arrow_back); b.toolbar.setNavigationOnClickListener{requireActivity().finish()}
  adapter=ReferensiAdapter({openForm(it)},{confirm(it)})
  b.rvReferensi.layoutManager=LinearLayoutManager(requireContext()); b.rvReferensi.adapter=adapter
  b.fabAdd.setOnClickListener{openForm(null)}; b.btnRefresh.setOnClickListener{load()}
 }
 override fun onResume(){super.onResume();load()}
 private fun openForm(item: Referensi?) { if(!RetrofitClient.configured){toast("Isi konfigurasi Supabase terlebih dahulu");return}; startActivity(Intent(requireContext(),ReferensiFormActivity::class.java).apply{if(item!=null){putExtra("id",item.id);putExtra("judul",item.judul);putExtra("penulis",item.penulis)}}) }
 private fun toast(message:String){context?.let{Toast.makeText(it,message,Toast.LENGTH_LONG).show()}}
 private fun load(){ val b=binding?:return; if(!RetrofitClient.configured){b.tvStatus.text="Isi Project URL dan publishable key di RetrofitClient.kt";return}; b.tvStatus.text="Memuat referensi…"; viewLifecycleOwner.lifecycleScope.launch{try{val data=RetrofitClient.service.list(RetrofitClient.API_KEY);adapter.update(data);b.tvStatus.text=if(data.isEmpty()) "Belum ada referensi" else "${data.size} referensi online"}catch(e:CancellationException){throw e}catch(e:Exception){b.tvStatus.text="Gagal memuat: ${e.message}"}} }
 private fun confirm(item:Referensi){AlertDialog.Builder(requireContext()).setTitle("Hapus referensi?").setMessage(item.judul).setNegativeButton("Batal",null).setPositiveButton("Hapus"){_,_->viewLifecycleOwner.lifecycleScope.launch{try{val result=RetrofitClient.service.delete(RetrofitClient.API_KEY,"eq.${item.id}");if(result.isSuccessful)load() else toast("Gagal: ${result.code()}")}catch(e:CancellationException){throw e}catch(e:Exception){toast("Koneksi gagal")}}}.show()}
 override fun onDestroyView(){binding?.rvReferensi?.adapter=null;binding=null;super.onDestroyView()}
}
