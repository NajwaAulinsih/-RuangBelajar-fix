package com.example.wawa_tia
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.wawa_tia.databinding.ActivityMainBinding
import com.example.wawa_tia.home.HomeFragment
import com.example.wawa_tia.explore.ExploreFragment
import com.example.wawa_tia.explore.MyRoomsFragment
import com.example.wawa_tia.notes.NotesFragment
import com.example.wawa_tia.profile.ProfileFragment
import com.example.wawa_tia.util.applySafeInsets

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySafeInsets()
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_explore -> ExploreFragment()
                R.id.nav_myrooms -> MyRoomsFragment()
                R.id.nav_notes -> NotesFragment()
                R.id.nav_profile -> ProfileFragment()
                else -> HomeFragment()
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment).commit()
            true
        }
        if (savedInstanceState == null) binding.bottomNavigation.selectedItemId = R.id.nav_home
    }
    fun showNotes() { binding.bottomNavigation.selectedItemId = R.id.nav_notes }
    fun explore() { binding.bottomNavigation.selectedItemId = R.id.nav_explore }
    fun openHomeFromNotes() { binding.bottomNavigation.selectedItemId = R.id.nav_home }
}
