package com.example.wawa_tia

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.wawa_tia.databinding.ActivityTutorialBinding
import com.example.wawa_tia.databinding.ItemTutorialBinding
import com.example.wawa_tia.util.applySafeInsets

private data class TutorialPage(
    val iconRes: Int,
    val backgroundRes: Int,
    val eyebrow: String,
    val title: String,
    val description: String
)

private class TutorialAdapter(
    private val pages: List<TutorialPage>
) : RecyclerView.Adapter<TutorialAdapter.Holder>() {
    class Holder(val binding: ItemTutorialBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(ItemTutorialBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int = pages.size

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val page = pages[position]
        val context = holder.itemView.context
        with(holder.binding) {
            ivIllustration.setImageResource(page.iconRes)
            illustrationCard.setCardBackgroundColor(ContextCompat.getColor(context, page.backgroundRes))
            tvIllustrationCaption.text = page.eyebrow
            tvTitle.text = page.title
            tvDescription.text = page.description
        }
    }
}

class TutorialActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityTutorialBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applySafeInsets()

        val pages = listOf(
            TutorialPage(
                R.drawable.ic_nav_search, R.color.peach,
                "01  /  TEMUKAN ROOM",
                "Cari ruang belajar yang cocok",
                "Jelajahi room berdasarkan mata kuliah dan topik. Temukan teman belajar untuk berdiskusi bersama."
            ),
            TutorialPage(
                R.drawable.ic_nav_rooms, R.color.teal,
                "02  /  GABUNG KOMUNITAS",
                "Belajar bareng jadi lebih mudah",
                "Lihat informasi room, pilih kelompok yang sesuai, lalu bergabung dengan komunitas belajarmu."
            ),
            TutorialPage(
                R.drawable.ic_nav_notes, R.color.blue,
                "03  /  DISKUSI DAN CATATAN",
                "Catat ide, bagikan pemahaman",
                "Gunakan chat room untuk latihan berdiskusi, dan simpan catatan penting agar materi mudah dipelajari kembali."
            )
        )

        binding.tutorialPager.adapter = TutorialAdapter(pages)
        binding.pageIndicator.attachTo(binding.tutorialPager)

        fun finishTutorial() {
            // Status tutorial bukan penentu layar pertama: keputusan hanya dari isLogin.
            // Ini membuat tutorial tampil lagi setelah logout, sesuai alur RuangBelajar.
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        binding.btnSkip.setOnClickListener { finishTutorial() }
        binding.btnNext.setOnClickListener {
            val current = binding.tutorialPager.currentItem
            if (current == pages.lastIndex) {
                finishTutorial()
            } else {
                binding.tutorialPager.setCurrentItem(current + 1, true)
            }
        }

        binding.tutorialPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.btnNext.text = if (position == pages.lastIndex) "Mulai Belajar" else "Lanjut"
                binding.tvPageNumber.text = "${position + 1} / ${pages.size}"
            }
        })
        binding.tvPageNumber.text = "1 / ${pages.size}"
    }
}
