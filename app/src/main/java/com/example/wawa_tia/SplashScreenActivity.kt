package com.example.wawa_tia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.wawa_tia.util.applySafeInsets
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Alur: sesi aktif -> Beranda; belum login / sudah logout -> Tutorial -> Login.
 * Tidak menggunakan flag "tutorial pernah dilihat", supaya tutorial tetap tampil
 * untuk pengguna yang keluar dari akun kemudian membuka aplikasi lagi.
 */
class SplashScreenActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen)
        applySafeInsets()

        lifecycleScope.launch {
            delay(1800L)
            val isLoggedIn = getSharedPreferences("ruang_pref", MODE_PRIVATE)
                .getBoolean("isLogin", false)

            val destination = if (isLoggedIn) {
                MainActivity::class.java
            } else {
                TutorialActivity::class.java
            }
            startActivity(Intent(this@SplashScreenActivity, destination))
            finish()
        }
    }
}
