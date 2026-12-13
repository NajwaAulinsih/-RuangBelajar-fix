package com.example.wawa_tia.data.model
import com.google.gson.annotations.SerializedName
data class Referensi(val id: Long, val judul: String, val penulis: String, @SerializedName("created_at") val createdAt: String? = null)
