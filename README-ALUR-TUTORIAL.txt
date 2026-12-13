RUANGBELAJAR — PERBAIKAN SPLASH → TUTORIAL → LOGIN

Alur yang sengaja diterapkan:
A. Belum login / baru pertama memasang / sudah logout:
   Splash Screen (1,8 detik) → Tutorial 3 slide → Login → Beranda.
B. Sesi login masih aktif:
   Splash Screen → Beranda (tutorial tidak ditampilkan).
C. Klik tombol Keluar pada Profil:
   Sesi login dihapus → Splash Screen → Tutorial → Login.

Tutorial:
- Geser horizontal melalui tiga slide atau tekan tombol Lanjut.
- Lewati membawa pengguna langsung ke halaman Login.
- Pada slide terakhir tombol menjadi Mulai Belajar.
- UI memakai warna cream, peach, teal, blue, dan terracotta.

File yang disesuaikan:
app/src/main/java/com/example/wawa_tia/SplashScreenActivity.kt
app/src/main/java/com/example/wawa_tia/TutorialActivity.kt
app/src/main/java/com/example/wawa_tia/profile/ProfileFragment.kt
app/src/main/res/layout/activity_tutorial.xml
app/src/main/res/layout/item_tutorial.xml

Catatan:
Tidak perlu Clear Storage untuk menguji tutorial bila status isLogin sudah false.
Jika kamu sedang login, pilih Profil → Keluar. Setelah itu tutorial ditampilkan.
Jangan menggunakan tombol Run tanpa menginstal build terbaru: pastikan Gradle Sync dan Run berhasil.
Pengujian emulator dan Gradle Build tidak dilakukan di lingkungan pembuat ZIP.
