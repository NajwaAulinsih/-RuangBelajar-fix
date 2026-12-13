# RuangBelajar — Proyek Praktikum Kotlin + XML

## Lima screen sesuai brief Figma
1. Onboarding (`OnboardingActivity`)
2. Beranda (`HomeFragment`)
3. Jelajahi Room (`ExploreFragment`)
4. Detail Room (`RoomDetailActivity`)
5. Room Chat (`RoomChatActivity`)

Layar pendukung: Login, Room Saya, Profil, Catatan Belajar.

## Menjalankan
Buka folder `RuangBelajar-master` di Android Studio, sinkronkan Gradle, lalu Run.
Login DEMO LOKAL: masukkan nama dan kata sandi apa saja yang tidak kosong. Ini **bukan autentikasi server**.

## Penyimpanan
- `SharedPreferences`: status onboarding, login demo, room yang diikuti.
- `Room Database`: catatan belajar dan pesan chat simulasi lokal.
- Room chat **tidak** menyinkronkan pesan antarperangkat. Tab Topik/Anggota/File merupakan data contoh, tidak mengunggah berkas sungguhan.
- Database bernama `ruangbelajar_database`, skema versi 2, berbeda dari database praktikum lama `app_database`; data lama tidak dimigrasikan.

## Adaptasi materi
- Activity, Intent, Fragment, XML, ViewBinding, Toolbar, menu, BottomNavigationView, RecyclerView, Adapter, TabLayout, TextInputLayout, AlertDialog, Toast, SharedPreferences, coroutine, Entity, DAO, Room.
- Modul Pertemuan 1–4, 8, 11 belum seluruhnya dapat diverifikasi; jangan klaim 100% cakupan sebelum audit materi tersebut.

## Keterbatasan
Proyek disiapkan dari ZIP sumber, tetapi belum berhasil diuji Gradle build/emulator di lingkungan ini. Pastikan Android SDK 37 dan JDK yang sesuai AGP 9.3.3 tersedia. Tidak ada backend chat, API real-time, atau file upload.


## Splash dan tutorial
SplashScreenActivity adalah LAUNCHER dan tampil 1,8 detik, lalu onboarding untuk instalasi pertama. Tombol Mulai Sekarang membuka TutorialActivity (3 slide ViewPager2 + DotsIndicator); Lewati / Mulai Belajar menyimpan flag onboarded dan membuka LoginActivity. Pada pembukaan berikutnya splash menuju login atau beranda sesuai sesi SharedPreferences. Untuk menguji ulang tutorial, hapus data aplikasi pada emulator.
