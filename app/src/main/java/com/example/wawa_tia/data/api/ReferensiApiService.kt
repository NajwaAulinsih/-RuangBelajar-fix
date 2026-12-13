package com.example.wawa_tia.data.api
import com.example.wawa_tia.data.model.Referensi
import retrofit2.Response
import retrofit2.http.*
interface ReferensiApiService {
 @Headers("Accept-Profile: mobile") @GET("referensi")
 suspend fun list(@Header("apikey") key: String, @Query("select") columns: String = "*", @Query("order") order: String = "id.desc"): List<Referensi>
 @Headers("Content-Profile: mobile") @POST("referensi")
 suspend fun add(@Header("apikey") key: String, @Body body: Map<String,String>): Response<Unit>
 @Headers("Content-Profile: mobile") @PATCH("referensi")
 suspend fun edit(@Header("apikey") key: String, @Query("id") id: String, @Body body: Map<String,String>): Response<Unit>
 @Headers("Content-Profile: mobile") @DELETE("referensi")
 suspend fun delete(@Header("apikey") key: String, @Query("id") id: String): Response<Unit>
}
