package com.example.wawa_tia.explore
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.wawa_tia.databinding.FragmentMyRoomsBinding
import com.example.wawa_tia.model.RoomCatalog
import com.example.wawa_tia.room.RoomChatActivity
class MyRoomsFragment:Fragment(){private var _b:FragmentMyRoomsBinding?=null
 override fun onCreateView(inflater:LayoutInflater,container:ViewGroup?,savedInstanceState:Bundle?):View{_b=FragmentMyRoomsBinding.inflate(inflater,container,false);return _b!!.root}
 override fun onResume(){super.onResume();val b=_b?:return;val prefs=requireContext().getSharedPreferences("joined_rooms",0);val rooms=RoomCatalog.rooms.filter{prefs.getBoolean("joined_${it.id}",false)};b.rvRooms.layoutManager=LinearLayoutManager(requireContext());b.rvRooms.adapter=RoomAdapter(rooms){startActivity(Intent(requireContext(),RoomChatActivity::class.java).putExtra("roomId",it.id))};b.subtitle.text=if(rooms.isEmpty())"Belum ada room yang diikuti. Jelajahi room dulu, ya!" else "${rooms.size} room yang kamu ikuti."}
 override fun onDestroyView(){_b=null;super.onDestroyView()}
}
