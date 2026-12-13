package com.example.wawa_tia
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wawa_tia.databinding.ActivityOnboardingBinding
import com.example.wawa_tia.util.applySafeInsets
class OnboardingActivity : AppCompatActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val binding = ActivityOnboardingBinding.inflate(layoutInflater)
  setContentView(binding.root)
  applySafeInsets()
  binding.btnStart.setOnClickListener {
   startActivity(Intent(this, TutorialActivity::class.java))
   finish()
  }
  binding.btnLogin.setOnClickListener {
   startActivity(Intent(this, TutorialActivity::class.java))
   finish()
  }
 }
}
