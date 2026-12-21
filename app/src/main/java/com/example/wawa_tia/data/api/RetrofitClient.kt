package com.example.wawa_tia.data.api
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object RetrofitClient {
 const val BASE_URL = "https://opgrdbmterncbnfwlinc.supabase.co/rest/v1/"
 const val API_KEY = "sb_publishable_fsaSNUEcnAmemoDF40CXrA__tI8FSMi"
 val configured get() = !BASE_URL.contains("GANTI") && !API_KEY.contains("GANTI")
 val service: ReferensiApiService by lazy { Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create()).build().create(ReferensiApiService::class.java) }
}
