package com.example.rocostertowing.data.api

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class Image(
    @SerializedName("image_url")
    val imageUser: String,
)
interface ApiService {
    @GET("towing.json")
    suspend fun getBannerImage(): Image
}
object ApiClient {
    private var retrofit: Retrofit? = null

    fun getClient(): ApiService {
        if (retrofit == null) {
            retrofit = Retrofit.Builder()
                .baseUrl(ApiConfig.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }
        return retrofit!!.create(ApiService::class.java)
    }
}
