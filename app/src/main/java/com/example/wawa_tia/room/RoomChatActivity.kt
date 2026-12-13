package com.example.wawa_tia.room
import android.os.Bundle
import com.example.wawa_tia.util.applySafeInsets
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wawa_tia.data.AppDatabase
import com.example.wawa_tia.data.entity.MessageEntity
import com.example.wawa_tia.databinding.ActivityRoomChatBinding
import com.example.wawa_tia.model.RoomCatalog
import com.google.android.material.tabs.TabLayout
import kotlinx.coroutines.launch
class RoomChatActivity:AppCompatActivity(){private lateinit var b:ActivityRoomChatBinding;private val adapter=ChatAdapter(emptyList());private val roomId by lazy{intent.getIntExtra("roomId",1)}
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);b=ActivityRoomChatBinding.inflate(layoutInflater);setContentView(b.root);applySafeInsets();b.toolbar.title=RoomCatalog.find(roomId).title;b.toolbar.setNavigationOnClickListener{finish()};b.rvMessages.layoutManager=LinearLayoutManager(this);b.rvMessages.adapter=adapter;listOf("Chat","Topik","Anggota","File").forEach{b.tabChat.addTab(b.tabChat.newTab().setText(it))};b.tabChat.addOnTabSelectedListener(object:TabLayout.OnTabSelectedListener{override fun onTabSelected(tab:TabLayout.Tab?){showTab(tab?.position?:0)};override fun onTabUnselected(tab:TabLayout.Tab?){};override fun onTabReselected(tab:TabLayout.Tab?){}});b.btnSend.setOnClickListener{val body=b.etMessage.text.toString().trim();if(body.isEmpty()){Toast.makeText(this,"Tulis pesan terlebih dahulu",Toast.LENGTH_SHORT).show();return@setOnClickListener};lifecycleScope.launch{AppDatabase.getInstance(this@RoomChatActivity).messageDao().insert(MessageEntity(roomId=roomId,sender=getSharedPreferences("ruang_pref",0).getString("username","Saya")?:"Saya",body=body));b.etMessage.text?.clear();loadChat()}};lifecycleScope.launch{val dao=AppDatabase.getInstance(this@RoomChatActivity).messageDao();if(dao.count(roomId)==0){dao.insert(MessageEntity(roomId=roomId,sender="Dimas",body="Halo semua, ada yang sudah paham tentang materi minggu ini?"));dao.insert(MessageEntity(roomId=roomId,sender="Nayla",body="Aku sudah, nanti aku coba jelasin ya."));dao.insert(MessageEntity(roomId=roomId,sender="Raka",body="Materi praktikum sudah aku upload ke room."))};loadChat()}}
 private fun showTab(pos:Int){b.messageComposer.visibility=if(pos==0)View.VISIBLE else View.GONE;if(pos==0){lifecycleScope.launch{loadChat()}}else{val r=RoomCatalog.find(roomId);val lines=when(pos){1->listOf("Topik • Pengenalan Kotlin","Topik • Layout & UI Android","Topik • Tugas Praktikum 1");2->listOf("Admin • Dimas","Admin • Nayla","Anggota • Raka","Anggota • Salsa");else->listOf("Materi_ViewBinding.pdf","Panduan_Kotlin.pdf","Tugas_Praktikum_1.pdf")};adapter.submit(lines.mapIndexed{index,s->MessageEntity(id=-(index+1),roomId=roomId,sender=s.substringBefore(" • ","Informasi"),body=s.substringAfter(" • ",s))})}}
 private suspend fun loadChat(){if(b.tabChat.selectedTabPosition!=0)return;val items=AppDatabase.getInstance(this).messageDao().forRoom(roomId);adapter.submit(items);if(items.isNotEmpty())b.rvMessages.scrollToPosition(items.lastIndex)}
}
