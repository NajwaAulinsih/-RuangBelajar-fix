RUANGBELAJAR — ANDROID STUDIO (BEIGE / TERRACOTTA EDITION)
=======================================================
Sumber: proyek Android Studio RuangBelajar P13, dikembangkan dari rancangan Figma.

MEMBUKA PROYEK
1. Ekstrak ZIP ini.
2. Android Studio > Open > pilih folder RuangBelajar-master (folder yang berisi settings.gradle.kts).
3. Tunggu Gradle Sync; gunakan JDK dan Android SDK yang cocok dengan Gradle proyek.
4. Klik Run pada emulator / perangkat Android.

ALUR APLIKASI
- Pertama kali: Splash Screen > Tutorial 3 slide > Login > Beranda.
- Berikutnya: Splash > Login (atau langsung Beranda bila sesi demo masih aktif).
- Beranda: cari dan filter room; navigasi ke Jelajahi / Catatan.
- Jelajahi: kategori dan urutan Terbaru / Paling Aktif / Populer.
- Detail Room: gabung room > chat.
- Room Saya: daftar room yang pernah diikuti.
- Catatan: Room Database lokal.
- Profil: Referensi Belajar Online (P13) dan logout.

SUPABASE P13
Project URL telah diisi: https://opgrdbmterncbnfwlinc.supabase.co/rest/v1/
Pada app/src/main/java/com/example/wawa_tia/data/api/RetrofitClient.kt,
ganti API_KEY = "sb_publishable_GANTI_DENGAN_KEY" dengan publishable key milikmu.
Jangan gunakan service_role atau secret key.
Perhatian: tabel latihan sebelumnya disiapkan dengan RLS nonaktif dan izin CRUD anonim.
JANGAN menggunakan data pribadi atau production; aktifkan RLS dengan kebijakan yang tepat
sebelum aplikasi dipakai secara publik.

CATATAN
- Ini ZIP kode sumber Android Studio, bukan APK dan bukan ZIP gambar.
- Semua fungsi lokal dipertahankan. Tampilan baru memakai XML, Material Components,
  logo buku dari rancangan Figma, warna cream/beige/terracotta.
- Proyek belum dibuild atau dijalankan pada emulator di lingkungan pembuatan ZIP.
- Apabila tampilan tutorial tidak muncul akibat status lama, clear storage emulator
  (akan menghapus pesan dan catatan lokal) atau uninstall app untuk reset.

