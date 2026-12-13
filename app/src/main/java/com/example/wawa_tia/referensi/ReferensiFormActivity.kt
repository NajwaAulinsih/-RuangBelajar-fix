package com.example.wawa_tia.referensi
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.wawa_tia.R
import com.example.wawa_tia.databinding.ActivityReferensiFormBinding
import com.example.wawa_tia.data.api.RetrofitClient
import com.example.wawa_tia.util.applySafeInsets
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException
class ReferensiFormActivity: AppCompatActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val b=ActivityReferensiFormBinding.inflate(layoutInflater);setContentView(b.root);applySafeInsets()
 val edit=intent.hasExtra("id");b.toolbar.title=if(edit) "Edit referensi" else "Tambah referensi";b.toolbar.setNavigationIcon(R.drawable.ic_arrow_back);b.toolbar.setNavigationOnClickListener{finish()};if(savedInstanceState==null){b.etJudul.setText(intent.getStringExtra("judul"));b.etPenulis.setText(intent.getStringExtra("penulis"))};b.btnSave.text=if(edit) "Update" else "Simpan"
 b.btnSave.setOnClickListener{val judul=b.etJudul.text.toString().trim();val penulis=b.etPenulis.text.toString().trim();if(judul.isBlank()||penulis.isBlank()){Toast.makeText(this,"Isi judul dan penulis",Toast.LENGTH_SHORT).show();return@setOnClickListener};b.btnSave.isEnabled=false;lifecycleScope.launch{try{val data=mapOf("judul" to judul,"penulis" to penulis);val api=RetrofitClient.service;val result=if(edit)api.edit(RetrofitClient.API_KEY,"eq.${intent.getLongExtra("id",0)}",data) else api.add(RetrofitClient.API_KEY,data);if(result.isSuccessful)finish() else Toast.makeText(this@ReferensiFormActivity,"Gagal: ${result.code()}",Toast.LENGTH_LONG).show()}catch(e:CancellationException){throw e}catch(e:Exception){Toast.makeText(this@ReferensiFormActivity,"Koneksi gagal",Toast.LENGTH_LONG).show()}finally{b.btnSave.isEnabled=true}}}
 }
}
