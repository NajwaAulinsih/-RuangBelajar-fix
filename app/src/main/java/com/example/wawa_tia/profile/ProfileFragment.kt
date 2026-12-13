package com.example.wawa_tia.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.wawa_tia.MainActivity
import com.example.wawa_tia.SplashScreenActivity
import com.example.wawa_tia.databinding.FragmentProfileBinding
import com.example.wawa_tia.referensi.ReferensiActivity

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = requireNotNull(_binding)

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.username.text = requireContext()
            .getSharedPreferences("ruang_pref", 0)
            .getString("username", "Mahasiswa")

        binding.btnNotes.setOnClickListener { (requireActivity() as MainActivity).showNotes() }
        binding.btnReferensi.setOnClickListener {
            startActivity(Intent(requireContext(), ReferensiActivity::class.java))
        }
        binding.btnLogout.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Keluar akun?")
                .setMessage("Kamu dapat masuk kembali kapan saja.")
                .setPositiveButton("Keluar") { _, _ ->
                    requireContext().getSharedPreferences("ruang_pref", 0)
                        .edit().putBoolean("isLogin", false).remove("username").apply()
                    // Kembali dari awal: Splash -> 3 slide Tutorial -> Login.
                    val intent = Intent(requireContext(), SplashScreenActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    startActivity(intent)
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
