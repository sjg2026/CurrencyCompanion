
package com.example.currencycompanion.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object HealthRetrofitInstance {

    private const val BASE_URL = "https://vaxy.app/en/"

    val api: HealthApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(HealthApi::class.java)
    }
}
