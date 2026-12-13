package com.example.wawa_tia
import android.content.Intent
import android.os.Bundle
import com.example.wawa_tia.util.applySafeInsets
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.wawa_tia.databinding.ActivityLoginBinding
class LoginActivity:AppCompatActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val b=ActivityLoginBinding.inflate(layoutInflater);setContentView(b.root);applySafeInsets();b.btnLogin.setOnClickListener { val user=b.etUsername.text.toString().trim();val pass=b.etPassword.text.toString();if(user.isBlank()||pass.isBlank()){Toast.makeText(this,"Isi nama pengguna dan kata sandi",Toast.LENGTH_SHORT).show();return@setOnClickListener};getSharedPreferences("ruang_pref",MODE_PRIVATE).edit().putBoolean("isLogin",true).putString("username",user).apply();startActivity(Intent(this,MainActivity::class.java));finish() } } }
