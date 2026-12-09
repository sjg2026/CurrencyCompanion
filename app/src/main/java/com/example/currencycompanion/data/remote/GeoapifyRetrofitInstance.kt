
package com.example.currencycompanion.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object GeoapifyRetrofitInstance {

    private const val BASE_URL = "https://api.geoapify.com/v2/"

    val api: GeoapifyApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GeoapifyApi::class.java)
    }
}
