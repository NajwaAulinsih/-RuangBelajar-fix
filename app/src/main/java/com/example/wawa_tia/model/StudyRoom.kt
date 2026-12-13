package com.example.wawa_tia.model

data class StudyRoom(val id: Int, val title: String, val subject: String, val members: Int, val online: Int, val tags: String)

object RoomCatalog {
    // ID tetap stabil agar daftar Room Saya dan pesan lokal dari versi sebelumnya tidak hilang.
    val rooms = listOf(
        StudyRoom(1, "Pemrograman Mobile - Kelas A", "Pemrograman Mobile", 142, 10, "Kotlin • Android Studio • Tugas"),
        StudyRoom(6, "Basis Data Lanjut", "Basis Data", 78, 6, "SQL • Normalisasi"),
        StudyRoom(7, "Statistika Dasar", "Statistika", 97, 4, "Uji Hipotesis • Regresi"),
        StudyRoom(3, "Jaringan Komputer", "Jaringan Komputer", 65, 7, "Cisco • Routing"),
        StudyRoom(8, "Android Studio", "Pemrograman Mobile", 208, 18, "Instalasi • Project • Debug"),
        StudyRoom(2, "Rekayasa Perangkat Lunak 2", "Rekayasa Perangkat Lunak", 132, 12, "Project • Design • Diskusi"),
        StudyRoom(4, "Interaksi Manusia Komputer", "IMK", 87, 5, "UI/UX • Tugas"),
        StudyRoom(5, "Matematika Diskrit", "Matematika", 120, 8, "Latihan Soal • UTS")
    )
    fun find(id: Int): StudyRoom = rooms.firstOrNull { it.id == id } ?: rooms.first()
}

